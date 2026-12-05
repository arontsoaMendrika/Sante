import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;

import main.java.model.Patient;
import main.java.service.PatientService;

public class QrCodeGenerator {

    private static final int QR_SIZE = 300;
    private static final Path CDN_ROOT = Path.of(
            System.getenv().getOrDefault("HOPITAL_CDN_DIR", "/usr/local/cdn"));
    private static final String BASE_URL = System.getenv().getOrDefault(
            "HOPITAL_BASE_URL", "http://localhost:77");

    public static void main(String[] args) throws Exception {
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("applicationContext.xml")) {
            PatientService service = context.getBean(PatientService.class);
            List<Patient> patients = service.lister();
            System.out.println(patients.size() + " patient(s) trouvé(s)");

            Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.MARGIN, 1);

            for (Patient patient : patients) {
                int id = patient.getIdPatient();
                Path directory = CDN_ROOT.resolve("patient").resolve(Integer.toString(id))
                        .resolve("qrcode");
                Path image = directory.resolve(id + "-qrcode.jpg");
                if (Files.isRegularFile(image)) {
                    System.out.println("Déjà présent, ignoré : " + image);
                    continue;
                }

                Files.createDirectories(directory);
                String target = BASE_URL + "/patient/" + id;
                MatrixToImageWriter.writeToPath(
                        new QRCodeWriter().encode(target, BarcodeFormat.QR_CODE,
                                QR_SIZE, QR_SIZE, hints),
                        "JPG", image);
                System.out.println("QR généré pour patient " + id + " -> " + image);
            }
        }
    }
}
