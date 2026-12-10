package main.java.service;

import java.nio.charset.StandardCharsets;

import org.springframework.stereotype.Service;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.MessageProperties;

/**
 * PRODUCER : envoie l'id_patient dans la queue RabbitMQ.
 * Il ne génère PAS le QR code : c'est le travail du consumer (programme à part).
 */
@Service
public class PatientQueueProducer {

    /** Nom de la queue : le consumer doit utiliser exactement le même. */
    public static final String QUEUE = "patient.qrcode";

    private static final String HOST = System.getenv().getOrDefault("RABBITMQ_HOST", "localhost");
    private static final int PORT = Integer.parseInt(System.getenv().getOrDefault("RABBITMQ_PORT", "5672"));
    private static final String USER = System.getenv().getOrDefault("RABBITMQ_USER", "guest");
    private static final String PASSWORD = System.getenv().getOrDefault("RABBITMQ_PASSWORD", "guest");

    /** Envoie l'id du patient. Ne lance jamais d'exception : le patient est déjà enregistré. */
    public void publier(int idPatient) {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(HOST);
        factory.setPort(PORT);
        factory.setUsername(USER);
        factory.setPassword(PASSWORD);

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {
            // durable=true : la queue survit à un redémarrage de RabbitMQ
            channel.queueDeclare(QUEUE, true, false, false, null);
            // PERSISTENT : le message est écrit sur disque
            channel.basicPublish("", QUEUE, MessageProperties.PERSISTENT_TEXT_PLAIN,
                    String.valueOf(idPatient).getBytes(StandardCharsets.UTF_8));
            System.out.println("[RabbitMQ] id_patient " + idPatient + " envoyé dans la queue " + QUEUE);
        } catch (Exception e) {
            System.err.println("[RabbitMQ] Envoi impossible pour le patient " + idPatient
                    + " (RabbitMQ démarré ?) : " + e.getMessage());
        }
    }
}
