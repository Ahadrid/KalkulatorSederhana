import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Kubus {
    private JFrame frmKubus;
    private JLabel lblSisi, hasil;
    private JButton btnHitung, btnKembali;
    private JTextField txtSisi;


    public Kubus(){
        frmKubus = new JFrame("Kubus");

        frmKubus.setSize(400, 300);
        frmKubus.setVisible(true);
        frmKubus.setLayout(null);
        frmKubus.getContentPane();

        lblSisi = new JLabel("Sisi");
        lblSisi.setBounds(30, 20, 200, 30);
        frmKubus.add(lblSisi);

        hasil = new JLabel("Hasil Volume Kubus = ");
        hasil.setBounds(30, 100, 200, 40);
        frmKubus.add(hasil);

        // TEKS FIELD
        txtSisi = new JTextField(10);
        txtSisi.setBounds(100, 20, 100, 30);
        frmKubus.add(txtSisi);

        btnHitung = new JButton("Hitung Volume");
        btnHitung.setBounds(100, 60, 150, 40 );
        frmKubus.add(btnHitung);

        btnHitung.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double sisi = Double.parseDouble(txtSisi.getText());
                    double volume = Math.pow(sisi, 3);
                    hasil.setText("Volume Kubus = " + volume);
                } catch (NumberFormatException ex) {
                    hasil.setText("Input tidak valid.");
                }
            }
        });

        btnKembali = new JButton("Kembali");
        btnKembali.setBounds(30, 150, 80, 30);
        frmKubus.add(btnKembali);

        btnKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new KalkulatorSederhana();
                frmKubus.setVisible(false);
            }
        });

//        frmKubus.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
