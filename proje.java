import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;


class proje extends JFrame {

    JButton btn, btn2, btn3;
    JTextField isim;
    JTextPane metin1,metin2;
    String oyuncuAdi = "";
    int sayac = 0;

    ArrayList<String> isimler = new ArrayList<>();
    ArrayList<Integer> skorlar = new ArrayList<>();

    proje() {
        //ANA EKRAN
        setLayout(null);
        metin1 = new JTextPane();
        metin1.setText("KÖSTEBEK");
        metin1.setBounds(105,25,100,20);
        metin1.setFont(new Font("Arial", Font.BOLD,15));
        metin1.setOpaque(false);
        metin1.setEditable(false);
        metin2 = new JTextPane();
        metin2.setText("OYUNU");
        metin2.setBounds(120,40,100,20);
        metin2.setFont(new Font("Arial", Font.BOLD,15));
        metin2.setOpaque(false);
        metin2.setEditable(false);
        isim = new JTextField();
        isim.setBounds(50,74,100,21);
        btn = new JButton("OYUNU BAŞLAT");
        btn.setBounds(70, 97, 150, 20);
        btn2 = new JButton("İSTATİSTİK");
        btn2.setBounds(70, 120, 150, 20);
        btn3 = new JButton("KAYDET");
        btn3.setBounds(150,74,100,20);
        btn.setForeground(Color.RED);
        btn2.setForeground(Color.RED);
        btn3.setForeground(Color.RED);
        btn3.setLayout(null);
        metin1.setLayout(null);
        metin2.setLayout(null);
        
        //BUTONLARIN İŞLEVLERİ
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                yenipencere2();
            }
        });
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                yenipencere1();
            }
        });
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                oyuncuAdi=isim.getText();

            }
        });

        add(btn);
        add(btn2);
        add(btn3);
        add(isim);
        add(metin1);
        add(metin2);
    }
    //OYUN KISMI
    void yenipencere1() {
        JFrame yeni = new JFrame("OYUN EKRANI");
        yeni.setSize(500, 500);
        yeni.setLocationRelativeTo(null);
        yeni.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //PENCEREYİ KAPATINCA KAYDETME
        yeni.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
            isimler.add(oyuncuAdi);
            skorlar.add(sayac);
            sayac = 0;
    }
});
        ImageIcon resim = new ImageIcon("arkaplan.png");
        JLabel arkaplan = new JLabel(resim);
        arkaplan.setBounds(0, 0, 500, 500);
        arkaplan.setLayout(null);
        

        JLabel skor = new JLabel("Skor: 0");
        skor.setBounds(380, 10, 100, 25);
        skor.setFont(new Font("Arial", Font.BOLD, 15));
        skor.setForeground(Color.BLACK);
        arkaplan.add(skor);  

        //İÇİ BOŞ KARE OLUŞTURMA
        JPanel izgaraPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int boyut = 71;
                for (int satir = 0; satir < 3; satir++) {
                    for (int sutun = 0; sutun < 3; sutun++) {
                        int x = sutun * boyut;
                        int y = satir * boyut;
                        g.drawRect(x, y, boyut, boyut);
                    }
                }
            }
        };
        izgaraPanel.setLayout(null);
        
        ImageIcon kost = new ImageIcon("images.jpg");
        Random rnd = new Random();
        JLabel[] resimler = new JLabel[9];
        for (int i = 0; i < 9; i++) {
            int sutun = i % 3;
            int satir = i / 3;
            int x = sutun * 70;
            int y = satir * 70;
            resimler[i] = new JLabel();
            resimler[i].setBounds(x, y, 69, 69);
            izgaraPanel.add(resimler[i]);

            int index = i;
            resimler[i].addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mousePressed(java.awt.event.MouseEvent e){
                    if(resimler[index].getIcon() != null){
                        resimler[index].setIcon(null);
                        sayac++;
                        skor.setText("Skor: " + sayac);
                        int yeni = rnd.nextInt(9);
                        resimler[yeni].setIcon(kost);
                    }
                }
            });

        }
        int baslangic = rnd.nextInt(9);
        resimler[baslangic].setIcon(kost);

        izgaraPanel.setOpaque(false);
        izgaraPanel.setBounds(140, 130, 220, 220);
        arkaplan.add(izgaraPanel);
        yeni.setContentPane(arkaplan);
        yeni.setVisible(true);
        yeni.setResizable(false);
    }
    //İSTATİSTİk
    void yenipencere2() {
        JFrame ist = new JFrame("İSTATİSTİK EKRANI");
        ist.setSize(500, 500);
        ist.setLocationRelativeTo(null);
        ist.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        int yOffset = 50;
        for (int i = 0; i < isimler.size(); i++) {
            JLabel satir = new JLabel(isimler.get(i) + " - " + skorlar.get(i) + " köstebek");
            satir.setBounds(160, yOffset, 300, 25);
            satir.setFont(new Font("Arial", Font.BOLD, 15));
            satir.setForeground(Color.BLACK);
            ist.add(satir);
            yOffset += 30;
}
        JTextField silIsim = new JTextField();
        silIsim.setBounds(120, 300, 150, 25);
        ist.add(silIsim);

        JButton silbtn = new JButton("SİL");
        silbtn.setBounds(280, 300, 80, 25);
        silbtn.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
           String aranan = silIsim.getText();
           int indeks = isimler.indexOf(aranan);
           if (indeks != -1) {
               isimler.remove(indeks);
               skorlar.remove(indeks);
               ist.dispose();
               yenipencere2();   
        }
    }
});
    ist.add(silbtn);
        ImageIcon res = new ImageIcon("arkaplan.png");
        JLabel ress = new JLabel(res);
        ress.setSize(500, 500);
        ist.add(ress);
        ist.setVisible(true);
        ist.setResizable(false);
        

    }
    public static void main(String[] args){
        proje p = new proje();
        p.setTitle("KÖSTEBEK OYUNU");
        p.setSize(300, 300);
        p.setLocationRelativeTo(null);
        p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon bas = new ImageIcon("arkaplan.png");
        JLabel ba = new JLabel(bas);
        ba.setSize(300, 300);
        p.add(ba);
        p.setVisible(true);
        p.setResizable(false);
    }
}