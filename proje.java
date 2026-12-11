import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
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
        JLabel kural = new JLabel("Sadece köstebeğe vur! Başka hayvan = kaybedersin");
        kural.setBounds(10, 145, 280, 20);
        kural.setFont(new Font("Arial", Font.BOLD, 11));
        kural.setForeground(Color.RED);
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
        add(kural);
    }
    //OYUN KISMI
    void yenipencere1() {
        JFrame yeni = new JFrame("OYUN EKRANI");
        yeni.setSize(500, 500);
        yeni.setLocationRelativeTo(null);
        yeni.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        boolean[] bitti = {false}; // yanlış hayvana basılınca true olur, skor iki kez kaydedilmez
        //PENCEREYİ KAPATINCA KAYDETME
        yeni.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
            if (bitti[0]) return;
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
        // Köstebek olmayan hayvan: buna basınca oyun biter
        ImageIcon kedi = kediResmi();
        Random rnd = new Random();
        JLabel[] resimler = new JLabel[9];
        // kostebekYeri[0]: köstebeğin olduğu kare, hayvanVar[i]: o karede başka hayvan var mı
        int[] kostebekYeri = {-1};
        boolean[] hayvanVar = new boolean[9];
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
                    if (bitti[0]) return;
                    if (hayvanVar[index]) {
                        // YANLIŞ HAYVAN: oyunu kaybet, skoru kaydet
                        bitti[0] = true;
                        isimler.add(oyuncuAdi);
                        skorlar.add(sayac);
                        int son = sayac;
                        sayac = 0;
                        JOptionPane.showMessageDialog(yeni,
                                "Yanlış hayvana bastın! Kaybettin.\nSkorun: " + son,
                                "OYUN BİTTİ", JOptionPane.WARNING_MESSAGE);
                        yeni.dispose();
                        return;
                    }
                    if (index == kostebekYeri[0]) {
                        sayac++;
                        skor.setText("Skor: " + sayac);
                        // Köstebek aynı kareye tekrar çıkmasın: yoksa vuruş algılanmamış gibi görünür
                        int yeniYer = rnd.nextInt(8);
                        if (yeniYer >= index) yeniYer++;
                        kostebekKoy(resimler, kost, kedi, kostebekYeri, hayvanVar, yeniYer, rnd);
                    }
                }
            });

        }
        kostebekKoy(resimler, kost, kedi, kostebekYeri, hayvanVar, rnd.nextInt(9), rnd);

        izgaraPanel.setOpaque(false);
        izgaraPanel.setBounds(140, 130, 220, 220);
        arkaplan.add(izgaraPanel);
        yeni.setContentPane(arkaplan);
        yeni.setVisible(true);
        yeni.setResizable(false);
    }
    // Köstebeği yerleştirir; skora göre 1-3 tane başka hayvanı da boş karelere koyar
    void kostebekKoy(JLabel[] resimler, ImageIcon kost, ImageIcon kedi, int[] kostebekYeri,
                     boolean[] hayvanVar, int yer, Random rnd) {
        for (int i = 0; i < 9; i++) {
            resimler[i].setIcon(null);
            hayvanVar[i] = false;
        }
        kostebekYeri[0] = yer;
        resimler[yer].setIcon(kost);
        int hayvanSayisi = sayac < 5 ? 1 : (sayac < 15 ? 2 : 3);
        ArrayList<Integer> boslar = new ArrayList<>();
        for (int i = 0; i < 9; i++) if (i != yer) boslar.add(i);
        for (int n = 0; n < hayvanSayisi; n++) {
            int k = boslar.remove(rnd.nextInt(boslar.size()));
            hayvanVar[k] = true;
            resimler[k].setIcon(kedi);
        }
    }

    // Ek resim dosyası gerekmesin diye kedi kodla çiziliyor
    static ImageIcon kediResmi() {
        BufferedImage img = new BufferedImage(69, 69, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color turuncu = new Color(240, 150, 50);
        // kulaklar
        g.setColor(turuncu);
        g.fillPolygon(new int[]{10, 18, 30}, new int[]{30, 6, 20}, 3);
        g.fillPolygon(new int[]{59, 51, 39}, new int[]{30, 6, 20}, 3);
        g.setColor(new Color(250, 190, 190));
        g.fillPolygon(new int[]{15, 19, 26}, new int[]{26, 13, 21}, 3);
        g.fillPolygon(new int[]{54, 50, 43}, new int[]{26, 13, 21}, 3);
        // kafa
        g.setColor(turuncu);
        g.fillOval(8, 16, 53, 47);
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(1.5f));
        g.drawOval(8, 16, 53, 47);
        // gözler
        g.setColor(new Color(90, 200, 90));
        g.fillOval(20, 30, 10, 12);
        g.fillOval(39, 30, 10, 12);
        g.setColor(Color.BLACK);
        g.fillOval(24, 32, 3, 9);
        g.fillOval(43, 32, 3, 9);
        // burun ve ağız
        g.setColor(new Color(230, 90, 120));
        g.fillPolygon(new int[]{31, 38, 34}, new int[]{46, 46, 50}, 3);
        g.setColor(Color.BLACK);
        g.drawLine(34, 50, 30, 54);
        g.drawLine(34, 50, 38, 54);
        // bıyıklar
        g.drawLine(26, 49, 6, 45);
        g.drawLine(26, 51, 6, 53);
        g.drawLine(42, 49, 63, 45);
        g.drawLine(42, 51, 63, 53);
        g.dispose();
        return new ImageIcon(img);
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