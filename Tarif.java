import java.util.ArrayList;
import java.util.List;

public class Tarif {
    public int id;
    public String ad;
    public String kategori;
    public int sureDk;
    public String malzemeler;

    public Tarif(int id, String ad, String kategori, int sureDk, String malzemeler) {
        this.id = id;
        this.ad = ad;
        this.kategori = kategori;
        this.sureDk = sureDk;
        this.malzemeler = malzemeler;
    }

    public String satirYap() {
        return id + ";" + ad + ";" + kategori + ";" + sureDk + ";" + malzemeler;
    }

    public static Tarif satirOku(String satirMetni) {
        if (satirMetni == null || satirMetni.trim().isEmpty()) {
            return null;
        }
        String[] parcalar = satirMetni.split(";", 5);
        if (parcalar.length < 5) {
            return null;
        }
        int parsedId = 0;
        int parsedSure = 0;
        try {
            parsedId = Integer.parseInt(parcalar[0].trim());
        } catch (NumberFormatException ignored) {
        }
        try {
            parsedSure = Integer.parseInt(parcalar[3].trim());
        } catch (NumberFormatException ignored) {
        }
        return new Tarif(
                parsedId,
                parcalar[1].trim(),
                parcalar[2].trim(),
                parsedSure,
                parcalar[4].trim()
        );
    }

    @Override
    public String toString() {
        return satirYap();
    }
}

class TarifDugumu {
    public Tarif veri;
    public TarifDugumu sonraki;

    public TarifDugumu(Tarif veri) {
        this.veri = veri;
        this.sonraki = null;
    }
}

class TarifListesi {
    private TarifDugumu bas;

    public TarifListesi() {
        this.bas = null;
    }

    public TarifDugumu getBas() {
        return bas;
    }

    public void setBas(TarifDugumu bas) {
        this.bas = bas;
    }

    public void ekle(Tarif tarif) {
        if (tarif == null) {
            return;
        }
        TarifDugumu yeni = new TarifDugumu(tarif);
        if (bas == null) {
            bas = yeni;
            return;
        }
        TarifDugumu gecici = bas;
        while (gecici.sonraki != null) {
            gecici = gecici.sonraki;
        }
        gecici.sonraki = yeni;
    }

    public boolean idIleSil(int id) {
        if (bas == null) {
            return false;
        }
        if (bas.veri.id == id) {
            bas = bas.sonraki;
            return true;
        }
        TarifDugumu onceki = bas;
        TarifDugumu simdiki = bas.sonraki;
        while (simdiki != null) {
            if (simdiki.veri.id == id) {
                onceki.sonraki = simdiki.sonraki;
                return true;
            }
            onceki = simdiki;
            simdiki = simdiki.sonraki;
        }
        return false;
    }

    public boolean idIleGuncelle(int id, String ad, String kategori, int sureDk, String malzemeler) {
        TarifDugumu gecici = bas;
        while (gecici != null) {
            if (gecici.veri.id == id) {
                gecici.veri.ad = ad;
                gecici.veri.kategori = kategori;
                gecici.veri.sureDk = sureDk;
                gecici.veri.malzemeler = malzemeler;
                return true;
            }
            gecici = gecici.sonraki;
        }
        return false;
    }

    public List<Tarif> malzemeyeGoreAra(String malzeme) {
        List<Tarif> bulunanlar = new ArrayList<>();
        if (malzeme == null) {
            return bulunanlar;
        }
        String aranan = malzeme.trim().toLowerCase();
        TarifDugumu gecici = bas;
        while (gecici != null) {
            if (gecici.veri.malzemeler.toLowerCase().contains(aranan)) {
                bulunanlar.add(gecici.veri);
            }
            gecici = gecici.sonraki;
        }
        return bulunanlar;
    }

    public void sureyeGoreSirala() {
        if (bas == null) {
            return;
        }
        boolean degisti;
        do {
            degisti = false;
            TarifDugumu gecici = bas;
            while (gecici.sonraki != null) {
                if (gecici.veri.sureDk > gecici.sonraki.veri.sureDk) {
                    Tarif geciciVeri = gecici.veri;
                    gecici.veri = gecici.sonraki.veri;
                    gecici.sonraki.veri = geciciVeri;
                    degisti = true;
                }
                gecici = gecici.sonraki;
            }
        } while (degisti);
    }

    public List<Tarif> tumunuGetir() {
        List<Tarif> sonuc = new ArrayList<>();
        TarifDugumu gecici = bas;
        while (gecici != null) {
            sonuc.add(gecici.veri);
            gecici = gecici.sonraki;
        }
        return sonuc;
    }
}