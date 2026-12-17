
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class DosyaYöneticisi {

    private String dosyaAdi;

    public DosyaYöneticisi(String dosyaAdi) {
        this.dosyaAdi = dosyaAdi;
    }

    // Dosyadaki verileri okur
    public List<String> dosyadanOku() {

        List<String> satirlar = new ArrayList<>();

        Path yol = Paths.get(dosyaAdi);

        if (!Files.exists(yol)) {
            return satirlar;
        }

        try {
            satirlar = Files.readAllLines(
                yol, StandardCharsets.UTF_8
            );

        } catch (IOException e) {
            System.out.println(
                "Dosya okuma hatasi: " + e.getMessage()
            );
        }

        return satirlar;
    }

    // Verileri dosyaya toplu olarak kaydeder
    public void dosyayaTopluYaz(List<String> satirlar) {

        try {
            Path yol = Paths.get(dosyaAdi);

            if (yol.getParent() != null) {
                Files.createDirectories(yol.getParent());
            }

            Files.write(
                yol,
                satirlar,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
            );

            System.out.println("Veriler basariyla kaydedildi.");

        } catch (IOException e) {
            System.out.println(
                "Dosya yazma hatasi: " + e.getMessage()
            );
        }
    }
}
