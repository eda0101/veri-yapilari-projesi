package tarifarayuz;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TarifIslemleri {

    public List<String> malzemeAra(List<String> satirlar, String malzeme) {
        List<String> bulunanlar = new ArrayList<>();
        if (satirlar == null || malzeme == null) {
            return bulunanlar;
        }
        String aranan = malzeme.trim().toLowerCase();
        if (aranan.isEmpty()) {
            return bulunanlar;
        }
        for (String s : satirlar) {
            if (s != null && s.toLowerCase().contains(aranan)) {
                bulunanlar.add(s);
            }
        }
        return bulunanlar;
    }

    public List<Tarif> satirlariTarifeCevir(List<String> satirlar) {
        List<Tarif> tarifler = new ArrayList<>();
        if (satirlar == null) {
            return tarifler;
        }
        for (String satir : satirlar) {
            Tarif tarif = Tarif.satirOku(satir);
            if (tarif != null) {
                tarifler.add(tarif);
            }
        }
        return tarifler;
    }

    public List<String> tarifleriSatiraCevir(List<Tarif> tarifler) {
        List<String> satirlar = new ArrayList<>();
        if (tarifler == null) {
            return satirlar;
        }
        for (Tarif tarif : tarifler) {
            if (tarif != null) {
                satirlar.add(tarif.satirYap());
            }
        }
        return satirlar;
    }

    public int sonrakiIdBul(List<Tarif> tarifler) {
        int enBuyukId = 0;
        if (tarifler != null) {
            for (Tarif tarif : tarifler) {
                if (tarif != null && tarif.id > enBuyukId) {
                    enBuyukId = tarif.id;
                }
            }
        }
        return enBuyukId + 1;
    }

    public List<Tarif> kategoriyeGoreFiltrele(List<Tarif> tarifler, String kategori) {
        List<Tarif> sonuc = new ArrayList<>();
        if (tarifler == null || kategori == null) {
            return sonuc;
        }
        String aranan = kategori.trim().toLowerCase();
        for (Tarif tarif : tarifler) {
            if (tarif != null && tarif.kategori.toLowerCase().contains(aranan)) {
                sonuc.add(tarif);
            }
        }
        return sonuc;
    }

    public List<Tarif> sureyeGoreSiralaKopya(List<Tarif> tarifler) {
        List<Tarif> kopya = new ArrayList<>();
        if (tarifler == null) {
            return kopya;
        }
        for (Tarif tarif : tarifler) {
            if (tarif != null) {
                kopya.add(tarif);
            }
        }
        kopya.sort(Comparator.comparingInt(t -> t.sureDk));
        return kopya;
    }

    public void dosyadanListeyeYukle(DosyaYöneticisi dosyaYoneticisi, TarifListesi liste) {
        if (dosyaYoneticisi == null || liste == null) {
            return;
        }
        List<String> satirlar = dosyaYoneticisi.dosyadanOku();
        for (Tarif tarif : satirlariTarifeCevir(satirlar)) {
            liste.ekle(tarif);
        }
    }

    public void listeyiDosyayaKaydet(DosyaYöneticisi dosyaYoneticisi, TarifListesi liste) {
        if (dosyaYoneticisi == null || liste == null) {
            return;
        }
        List<String> satirlar = tarifleriSatiraCevir(liste.tumunuGetir());
        dosyaYoneticisi.dosyayaTopluYaz(satirlar);
    }
}
