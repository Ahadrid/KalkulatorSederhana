import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Tabung {
    private JFrame frmTabung;
    private JLabel lbljari2, lblTinggi, lblHasil;
    private JTextField txtJari2, txtTinggi;
    private JButton btnHitung, btnKembali;

    public Tabung(){
        frmTabung = new JFrame("Tabung");
        frmTabung.setSize(400, 300);
        frmTabung.setVisible(true);
        frmTabung.setLayout(null);
        frmTabung.getContentPane();

        //Label
        lbljari2 = new JLabel("Jari-jari");
        lbljari2.setBounds(30,20, 100, 30);
        frmTabung.add(lbljari2);

        lblTinggi = new JLabel("Tinggi");
        lblTinggi.setBounds(30,60, 100, 30);
        frmTabung.add(lblTinggi);

        lblHasil = new JLabel("Hasil Volume Tabung = ");
        lblHasil.setBounds(30,140, 300, 30);
        frmTabung.add(lblHasil);

        //tesk field
        txtJari2 = new JTextField(10);
        txtJari2.setBounds(100, 20, 100, 30);
        frmTabung.add(txtJari2);

        txtTinggi = new JTextField(10);
        txtTinggi.setBounds(100, 60, 100, 30);
        frmTabung.add(txtTinggi);

        btnHitung = new JButton("Hitung Volume");
        btnHitung.setBounds(120, 100, 150, 40);
        frmTabung.add(btnHitung);

        btnHitung.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double jari2 = Double.parseDouble(txtJari2.getText());
                    double tinggi = Double.parseDouble(txtTinggi.getText());
                    double volume = Math.PI * Math.pow(jari2, 2) * tinggi;
                    lblHasil.setText("Hasil Volume Tabung = " + volume);

                } catch (NumberFormatException ex){
                    lblHasil.setText("Input tidak Valid");
                }
            }
        });

        btnKembali = new JButton("Kembali");
        btnKembali.setBounds(30, 200, 80, 30);
        frmTabung.add(btnKembali);

        btnKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new KalkulatorSederhana();
                frmTabung.setVisible(false);
            }
        });

        frmTabung.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
