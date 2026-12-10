import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

/**
 * CONSUMER (programme autonome) : lit les id_patient dans la queue RabbitMQ
 * et génère le QR code de chaque patient.
 * Il n'a pas besoin de la base ni de Spring : l'id suffit pour construire l'URL du QR.
 */
public class QrCodeConsumer {

    // Doit être identique à PatientQueueProducer.QUEUE
    private static final String QUEUE = "patient.qrcode";

    private static final int QR_SIZE = 300;
    private static final Path CDN_ROOT = Path.of(
            System.getenv().getOrDefault("HOPITAL_CDN_DIR", "/usr/local/cdn"));
    private static final String BASE_URL = System.getenv().getOrDefault(
            "HOPITAL_BASE_URL", "http://localhost:77").replaceAll("/+$", "");

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(System.getenv().getOrDefault("RABBITMQ_HOST", "localhost"));
        factory.setPort(Integer.parseInt(System.getenv().getOrDefault("RABBITMQ_PORT", "5672")));
        factory.setUsername(System.getenv().getOrDefault("RABBITMQ_USER", "guest"));
        factory.setPassword(System.getenv().getOrDefault("RABBITMQ_PASSWORD", "guest"));

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        // Même déclaration que le producer (si la queue existe déjà, rien ne change)
        channel.queueDeclare(QUEUE, true, false, false, null);
        // Un seul message à la fois : on n'en reçoit un nouveau qu'après l'ack du précédent
        channel.basicQos(1);

        System.out.println("[Consumer] En attente de messages sur la queue " + QUEUE
                + " (Ctrl+C pour arrêter)");

        DeliverCallback onMessage = (consumerTag, delivery) -> {
            long tag = delivery.getEnvelope().getDeliveryTag();
            String body = new String(delivery.getBody(), StandardCharsets.UTF_8).trim();
            try {
                int id = Integer.parseInt(body);
                Path image = genererQr(id);
                System.out.println("[Consumer] QR généré pour patient " + id + " -> " + image);
                channel.basicAck(tag, false);          // OK : RabbitMQ peut supprimer le message
            } catch (NumberFormatException e) {
                System.err.println("[Consumer] Message invalide ignoré : \"" + body + "\"");
                channel.basicNack(tag, false, false);  // inutilisable : on le jette
            } catch (Exception e) {
                System.err.println("[Consumer] Erreur, nouvel essai dans 5 s : " + e.getMessage());
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
                channel.basicNack(tag, false, true);   // on le remet dans la queue
            }
        };

        // autoAck=false : c'est nous qui confirmons (ack) quand le QR est bien écrit
        channel.basicConsume(QUEUE, false, onMessage, consumerTag -> { });
    }

    private static Path genererQr(int id) throws Exception {
        Path directory = CDN_ROOT.resolve("patient").resolve(Integer.toString(id)).resolve("qrcode");
        Path image = directory.resolve(id + "-qrcode.jpg");
        Files.createDirectories(directory);

        Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        hints.put(EncodeHintType.MARGIN, 1);
        String target = BASE_URL + "/patient/" + id;
        MatrixToImageWriter.writeToPath(
                new QRCodeWriter().encode(target, BarcodeFormat.QR_CODE, QR_SIZE, QR_SIZE, hints),
                "JPG", image);
        return image;
    }
}
