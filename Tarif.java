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
}
class TarifDugumu {
    Tarif veri;
    TarifDugumu sonraki;

    TarifDugumu(Tarif veri) {
        this.veri = veri;
        this.sonraki = null;
    }
}

class TarifListesi {
    private TarifDugumu bas;

    public void ekle(Tarif yeniTarif) {
        TarifDugumu yeniDugum = new TarifDugumu(yeniTarif);
        if (bas == null) {
            bas = yeniDugum;
            return;
        }
        TarifDugumu gecici = bas;
        while (gecici.sonraki != null) {
            gecici = gecici.sonraki;
        }
        gecici.sonraki = yeniDugum;
    }

    public void listele() {
        TarifDugumu gecici = bas;
        while (gecici != null) {
            System.out.println(gecici.veri.satirYap());
            gecici = gecici.sonraki;
        }
    }
}
