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

    private List<Tarif> tarifler;
    private int sonrakiId = 1;
    
    public TarifArayuz() {
        txtAd = new JTextField();
        txtKategori = new JTextField();
        txtSure = new JTextField();
        txtMalzeme = new JTextField();
        txtEkran = new JTextArea();
        tarifler = new ArrayList<>(); 
        
        setTitle("Yemek Tarifi ve Malzeme Yonetimi Uygulaması");
        setSize(700, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
            tarifler.sort(comparingInt ( t -> t.sureDk));
            ekraniGuncelle(tarifler);
        });     
        btnSorgula.addActionListener ( e -> sogula());
        btnTumu.addActionListener ( e -> ekraniGuncelle(tarifler));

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
    }
 private void kaydet() { 
     try {
            String ad = txtAd.getText().trim();
            String kat = txtKategori.getText().trim();
            String malz = txtMalzeme.getText().trim();
            int sure = Integer.parseInt(txtSure.getText().trim());
            if ( ad.isEmpty() || kat.isEmpty || malz.isEmpty()) {
                JOptionPane.showMessageDialog ( this, "Tüm alanları doldurun.");
                return;
    
        }     

        tarifler.add( new tarif (sonrakiId++, ad, kat, sure, malz));
        yenile(tarifler);
        txtAd.setText(""); 
        txtKategori.setText("");
        txtSure.setText("");
        txtMalzeme.setText(""); 
     } catch (NumberFormatException ex) {
         JOptionPane.showMessageDialog(this, "Süre sayı olmalı.");
     } 
 }

private void sil() {
    try { 
          String g = JOptionPane.showInputDialog(this, "Silinecek ID: ");
          if (g == null) return;
          if (!=tarifler.removeIf(t -> t.id == Integer.parseInt(g.trim()))){
              JOptionPane.showMessageDialog(this, "ID bulunamadı.");
          }
          yenile(tarifler);
    } catch (Exception ex){
        JOptionPane.showMessageDialog(this, "Geçerli ID girin:");
    }
}
private  void guncelle(){
    try {
         String g = JOptinPane.showInputDialog(this, "Güncellenecek ID: ");
         if ( g == null) return;
         int id = Integer.parseInt(g.trim());
         for (Tarif t : tarifler){
             if(t.id == id) {
                 t.ad = txtAd.getText().trim();
                 t.kategori = txtKategori.getText().trim();
                 t.sureDk = Integer.parseInt(txtSure.getText().trim());
                 t.malzemeler = txtMalzeme.getText().trim();
                 yenile(tarifler);
                 return;
             }
         }
        JOptionPane.showMessageDialog(this, "ID bulunamadı.");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Alanları ve ID'yi kontrol edin.");
    }
}
    
private void sorgula(){
    String m = JOptionPane.showInputDialog(this, "Malzeme ara: ");
    if ( m == null) || m.trim().isEmpty()) return;
    List<Tarif> bul = new ArrayList<>();
    for (Tarif t: tarifler){
       if (t.malzemeler.tolowerCase().contains(m.trim().tolowerCase())) bul.add(t);
    }
    yenile(bul);
}

private void yenile(){
    txtEkran.setText("");
    for (Tarif t : Liste) txtEkran.append(t.satirYap() + "\n");
}

static class Tarif {
    int id, sureDK;
    Strind ad, kategori,malzemeler;

    Tarif(int id, String ad, String kategori, int sureDK, String malzemeler) {
        this.id = id;
        this.ad = ad;
        this.kategori = kategori;
        this.sureDK = sureDK;
        this.malzemeler = malzemeler;
    }
    String satirYap(){
        return id + ";" + ad + ";" + kategori + ";" sureDK + ";" + malzemeler;
    }
}
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new TarifArayuz().setVisible(true));
    }
}

