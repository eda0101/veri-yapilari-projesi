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

