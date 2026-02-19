import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KalkulatorSederhana {
    private JFrame frame;
    private  JButton btnKubus, btnBalok, btnTabung;

    public KalkulatorSederhana(){
        frame = new JFrame("Kalkulator Sederhana Hitung Volume Bangun Ruang");
        btnKubus = new JButton("Kubus");
        btnBalok = new JButton("Balok");
        btnTabung = new JButton("Tabung");

        frame.setSize(500, 300);
        frame.getContentPane();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        btnKubus.setBounds(130, 60, 200, 30);
        frame.add(btnKubus);
        btnKubus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Kubus();
                frame.setVisible(false);
            }
        });

        btnBalok.setBounds(130, 100, 200, 30);
        frame.add(btnBalok);
        btnBalok.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Balok();
                frame.setVisible(false);
            }
        });

        btnTabung.setBounds(130, 140, 200, 30);
        frame.add(btnTabung);
        btnTabung.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Tabung();
                frame.setVisible(false);
            }
        });

        //Eksekusi Tampilan
        frame.setLayout(null);
        frame.setVisible(true);

    }
}
