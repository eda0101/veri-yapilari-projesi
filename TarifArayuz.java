package tarifarayuz;

import javax.swing.*;
import java.awt.*;

public class TarifArayuz extends JFrame {
    private JTextField txtAd;
    private JTextField txtKategori;
    private JTextField txtSure;
    private JTextField txtMalzeme;
    private JTextArea txtEkran;

    public TarifArayuz() {
        setTitle("Yemek Tarifi ve Malzeme Yonetimi");
        setSize(580, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        txtAd = new JTextField();
        txtKategori = new JTextField();
        txtSure = new JTextField();
        txtMalzeme = new JTextField();

        form.add(new JLabel("Tarif Adi:"));
        form.add(txtAd);
        form.add(new JLabel("Kategori:"));
        form.add(txtKategori);
        form.add(new JLabel("Sure (dk):"));
        form.add(txtSure);
        form.add(new JLabel("Malzemeler:"));
        form.add(txtMalzeme);

        txtEkran = new JTextArea();
        txtEkran.setEditable(false);

        JPanel butonlar = new JPanel(new FlowLayout());
        JButton btnKaydet = new JButton("Kaydet");
        JButton btnSil = new JButton("Sil");
        JButton btnGuncelle = new JButton("Guncelle");
        JButton btnSirala = new JButton("Sirala");
        JButton btnSorgula = new JButton("Sorgula");

        btnKaydet.addActionListener(e -> {
            String satir = txtAd.getText() + ";" + txtKategori.getText() + ";"
                    + txtSure.getText() + ";" + txtMalzeme.getText();
            txtEkran.append(satir + "\n");
        });

        butonlar.add(btnKaydet);
        butonlar.add(btnSil);
        butonlar.add(btnGuncelle);
        butonlar.add(btnSirala);
        butonlar.add(btnSorgula);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(txtEkran), BorderLayout.CENTER);
        add(butonlar, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TarifArayuz().setVisible(true));
    }
}

