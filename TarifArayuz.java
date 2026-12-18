package tarifarayuz;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class TarifArayuz extends JFrame {
    private JTextField txtAd;
    private JTextField txtKategori;
    private JTextField txtSure;
    private JTextField txtMalzeme;
    private JTextArea txtEkran;

    private TarifListesi Liste;
    private DosyaYöneticisi dosyaYoneticisi;
    private int sonrakiId = 1;
    
    public TarifArayuz() {
        txtAd = new JTextField();
        txtKategori = new JTextField();
        txtSure = new JTextField();
        txtMalzeme = new JTextField();
        txtEkran = new JTextArea();

        Liste = new TarifListesi();
        dosyaYoneticisi = new DosyaYöneticisi("tarifler.txt");
        
        setTitle("Yemek Tarifi ve Malzeme Yonetimi Uygulaması");
        setSize(700, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel(new GridLayout(4, 2, 6, 6));

        form.add(new JLabel("Tarif Adi:"));
        form.add(txtAd);
        form.add(new JLabel("Kategori:"));
        form.add(txtKategori);
        form.add(new JLabel("Sure (dk):"));
        form.add(txtSure);
        form.add(new JLabel("Malzemeler:"));
        form.add(txtMalzeme);

        txtEkran.setEditable(false);

        JButton btnKaydet = new JButton("Kaydet");
        JButton btnSil = new JButton("Sil");
        JButton btnGuncelle = new JButton("Guncelle");
        JButton btnSirala = new JButton("Sirala");
        JButton btnSorgula = new JButton("Sorgula");
        JButton btnTumu = new JButton ("Tümünü Göster");

        btnKaydet.addActionListener(e -> kaydet());
        btnSil.addActionListener ( e -> sil());
        btnGuncelle.addActionListener( e -> guncelle());
        btnSirala.addActionListener( e -> {
           Liste.sureyeGoreSirala();
            ekraniGuncelle(Liste.tumunuGetir());
            dosyayaKaydet();
        });
        btnSorgula.addActionListener ( e -> sogula());
        btnTumu.addActionListener ( e -> ekraniGuncelle(Liste.tumunuGetir()));

        JPanel butonlar = new JPanel ( new FlowLayout());
        butonlar.add(btnKaydet);
        butonlar.add(btnSil);
        butonlar.add(btnGuncelle);
        butonlar.add(btnSirala);
        butonlar.add(btnSorgula);
        butonlar.add(btnTumu);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(txtEkran), BorderLayout.CENTER);
        add(butonlar, BorderLayout.SOUTH);

        dosyadanYukle();
        ekraniGuncelle(Liste.tumunuGetir());        
    }

 private void dosyadanYukle(){
     List<String> satirlar = dosyaYoneticisi.dosyadanOku();
     int enBuyukId = 0;
     for (String satir : satirlar){
         Tarif t = Tarif.satirOku(satir);
         if ( t != null ) {
             Liste.ekle(t);
             if (t.id > enBuyukId) {
                 enBuyukId = t.id;
             }
         }
     }
     sonrakiId = enBuyukId + 1;
 }
             
 private void dosyayaKaydet() {
     List<String> satirlar = new ArrayList<>();
     for (Tarif t : Liste.tumunuGetir()){
         satirlar.add(t.satirYap());
     }
     dosyaYoneticisi.dosyayaTopluYaz(satirlar);
 }
      
 private void kaydet() { 
     try {
            String ad = txtAd.getText().trim();
            String kat = txtKategori.getText().trim();
            String malz = txtMalzeme.getText().trim();
            int sure = Integer.parseInt(txtSure.getText().trim());
         
            if ( ad.isEmpty() || kat.isEmpty || malz.isEmpty() sure <= 0 ) {
                uyari ("Lütfen tüm alanları geçerli değerlerle doldurun.");
                return;
        }     

        Liste.ekle( new tarif (sonrakiId++, ad, kat, sure, malz));
        dosyayaKaydet();
        ekraniGuncelle(Liste.tumunuGetir());
        formuTemizle();     
     } catch (NumberFormatException ex) {
         uyari("Süre alanına geçerli bir tam sayı girin");
     } 
 }

private void sil() {
    try { 
          String giris = JOptionPane.showInputDialog(this, "Silinecek tarifin ID numarasını girin: ");
          if (giris == null || giris.trim().isEmpty()) return;

        int id = Integer.parseInt(giris.trim());
        if (Liste.idIleSil(id)) {
            dosyayaKaydet();
            ekraniGuncelle(Liste.tumunuGetir());
            uyari("Tarif silindi");
        } else {
            uyari("Bu id ile kayıt bulunamadı");
    } catch (Exception ex){
      uyari("Geçerli bir sayısal ID girin:");
    }
}
    
private  void guncelle(){
    try {
         String giris = JOptinPane.showInputDialog(this, "Güncellenecek tarifin ID numarasını girin: ");
         if ( giris == null || giris.trim().isEmpty()) return;
        
         int id = Integer.parseInt(giris.trim());
         String ad = txtAd.getText().trim();
         String kategori = txtKatrgori.getText().trim();
         String malzeme = txtMalzeme.getText().trim();
         int sure = Integer.parseInt(txtSure.getText().trim());

        if (ad.isEmpty() || kategori.isEmpty() || malzeme.isEmpty() || sure <= 0){
            uyari("Tüm alanları geçerli değerlerle doldurun.");
            return;
        }
        if (Liste.idIleGuncelle(id, ad, kategori, sure, malzeme)){
            dosyayaKaydet();
            ekreniGuncelle(Liste.tumunuGetir());
            formuTemizle();
            uyari("Tarif guncellendi");
        } else { 
            uyari("Bu ID ile kayıt bulunamadı");
        }
    } catch (NumberFormatException ex) {
        uyari("Geçerli bir ID ve sayısal süre girin.");
    }
}
    
private void sorgula(){
    String aranan = JOptionPane.showInputDialog(this, "Aranacak malzemeyi girin: ");
    if ( aranan == null) || aranan.trim().isEmpty()) return;
    
    List<Tarif> bulunanlar = Liste.malzemeyeGoreAra(aranan.trim());
    if (bulunanlar.isEmpty()){
        uyari("Bu malzemeyi içeren tarif bulunamadı.");
    } else {
        ekraniGuncelle(bulunanlar);
    }
}

private void ekraniGuncelle(List<Tarif> TarifListesi){
    txtEkran.setText("");
    for(Tarif t : tarifListesi){
        txtEkran.append(t.satirYap() + "/n");
    }
}

private void formuTemizle(){
    txtAd.setText("");
    txtKategori.setText("");
    txtSure.setText("");
    txtMalzeme.setText("");
}

private void uyar(String mesaj){
    JOptionPane.showMessageDialog(this, mesaj);
}


    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new TarifArayuz().setVisible(true));
    }
}

