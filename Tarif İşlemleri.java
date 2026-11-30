import java.util.ArrayList;
import java.util.List;

public class TarifIslemleri {

    public List<String> malzemeAra(List<String> satirlar, String malzeme) {
        List<String> bulunanlar = new ArrayList<>();
        if (satirlar == null || malzeme == null) {
            return bulunanlar;
        }
        String aranan = malzeme.toLowerCase();
        for (String s : satirlar) {
            if (s != null && s.toLowerCase().contains(aranan)) {
                bulunanlar.add(s);
            }
        }
        return bulunanlar;
    }
}
