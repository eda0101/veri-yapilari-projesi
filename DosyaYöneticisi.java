import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DosyaYöneticisi {
    private String dosyaAdi;

    public DosyaYöneticisi(String dosyaAdi) {
        this.dosyaAdi = dosyaAdi;
    }

    public List<String> dosyadanOku() {
        List<String> satirlar = new ArrayList<>();
        File f = new File(dosyaAdi);
        if (!f.exists()) return satirlar;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                if (!satir.trim().isEmpty()) satirlar.add(satir);
            }
        } catch (IOException e) {
            System.out.println("Okuma hatasi: " + e.getMessage());
        }
        return satirlar;
    }

    public void dosyayaTopluYaz(List<String> satirlar) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(dosyaAdi, false))) {
            for (String s : satirlar) {
                bw.write(s);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Yazma hatasi: " + e.getMessage());
        }
    }
}