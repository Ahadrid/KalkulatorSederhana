import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Balok {
    private JFrame frmBalok;
    private JLabel lblPanjang, lblLebar, lblTinggi, lblHasil;
    private JTextField txtPanjang, txtLebar, txtTinggi;
    private JButton btnHitung, btnKembali;


    public Balok(){
        frmBalok = new JFrame("Balok");

        frmBalok.setSize(400, 300);
        frmBalok.setVisible(true);
        frmBalok.setLayout(null);
        frmBalok.getContentPane();
//        frmBalok.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Masukkan Label
        lblPanjang = new JLabel("Panjang");
        lblPanjang.setBounds(30, 20, 100, 30);
        frmBalok.add(lblPanjang);

        lblLebar = new JLabel("Lebar");
        lblLebar.setBounds(30, 60, 100, 30);
        frmBalok.add(lblLebar);

        lblTinggi = new JLabel("Tinggi");
        lblTinggi.setBounds(30, 100, 100, 30);
        frmBalok.add(lblTinggi);

        lblHasil = new JLabel("Hasil Volume Balok = ");
        lblHasil.setBounds(30, 180, 200, 30);
        frmBalok.add(lblHasil);

        //Text Field
        txtPanjang = new JTextField(10);
        txtPanjang.setBounds(120, 20, 100, 30);
        frmBalok.add(txtPanjang);

        txtLebar = new JTextField(10);
        txtLebar.setBounds(120, 60, 100, 30);
        frmBalok.add(txtLebar);

        txtTinggi = new JTextField(10);
        txtTinggi.setBounds(120, 100, 100, 30);
        frmBalok.add(txtTinggi);

        btnHitung = new JButton("Hitung Volume");
        btnHitung.setBounds(120, 140, 150, 30);
        frmBalok.add(btnHitung);

        btnHitung.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double panjang = Double.parseDouble(txtPanjang.getText());
                    double lebar = Double.parseDouble(txtLebar.getText());
                    double tinggi = Double.parseDouble(txtTinggi.getText());
                    double volume = panjang*lebar*tinggi;
                    lblHasil.setText("Hasil Volume Balok = " + volume);

                } catch (NumberFormatException ex){
                    lblHasil.setText("Input tidak valid");
                }
            }
        });

        btnKembali = new JButton("Kembali");
        btnKembali.setBounds(30, 220, 80, 30);
        frmBalok.add(btnKembali);

        btnKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new KalkulatorSederhana();
                frmBalok.setVisible(false);
            }
        });

//        frmBalok.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
