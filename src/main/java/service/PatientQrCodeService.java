package main.java.service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;

import main.java.model.Patient;

@Service
public class PatientQrCodeService {

    private static final int QR_SIZE = 300;
    private static final Path CDN_ROOT = Path.of(
            System.getenv().getOrDefault("HOPITAL_CDN_DIR", "/usr/local/cdn"));
    private static final String CDN_URL = System.getenv().getOrDefault(
            "HOPITAL_CDN_URL", "http://localhost:8888");
    private static final String QR_TARGET_BASE_URL = System.getenv().getOrDefault(
            "HOPITAL_BASE_URL", "http://localhost:77").replaceAll("/+$", "");

    public void generer(Patient patient) {
        int id = patient.getIdPatient();
        Path image = cheminImage(id);
        try {
            java.nio.file.Files.createDirectories(image.getParent());
            Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.MARGIN, 1);
            String target = QR_TARGET_BASE_URL + "/patient/" + id;
            MatrixToImageWriter.writeToPath(
                    new QRCodeWriter().encode(target, BarcodeFormat.QR_CODE,
                            QR_SIZE, QR_SIZE, hints),
                    "JPG", image);
        } catch (IOException | WriterException e) {
            throw new IllegalStateException(
                    "Impossible de générer le QR du patient " + id
                            + ". Vérifiez HOPITAL_CDN_DIR et les droits d'écriture.",
                    e);
        }
    }

    public boolean estDisponible(Patient patient) {
        int id = patient.getIdPatient();
        return java.nio.file.Files.isRegularFile(cheminImage(id));
    }

    public String urlImage(Patient patient) {
        int id = patient.getIdPatient();
        return CDN_URL + "/patient/" + id + "/qrcode/" + id + "-qrcode.jpg";
    }

    private Path cheminImage(int id) {
        return CDN_ROOT.resolve("patient").resolve(Integer.toString(id))
                .resolve("qrcode").resolve(id + "-qrcode.jpg");
    }
}
