# Köstebek Oyunu 🐹

### ▶️ [OYNA: meminas.github.io/kostebeksel](https://meminas.github.io/kostebeksel/)

Telefonda veya bilgisayarda tarayıcıdan hemen oyna, kurulum gerekmez.

Java (Swing) ile yapılmış basit bir "köstebek vurma" tarzı mini oyun. Ana ekrandan isim girip oyunu başlatabilir, 3x3'lük bir ızgarada rastgele beliren köstebeğe tıklayarak skor toplayabilir ve istatistik ekranından geçmiş skorları görebilirsin.

## 🌐 Web / Telefon Sürümü

`docs/` klasöründe oyunun HTML/JavaScript sürümü var. Telefonda ve bilgisayarda tarayıcıdan oynanır, kurulum gerekmez.

- **Yerelde:** `docs/index.html` dosyasını tarayıcıda aç.
- **İnternette (GitHub Pages):** Depo ayarlarında *Settings → Pages → Branch: `main`, klasör: `/docs`* seç ve kaydet. Birkaç dakika sonra oyun `https://meminas.github.io/kostebeksel/` adresinde açılır.

Masaüstü sürümünden farklar: oyun pencere kapatılarak değil **OYUNU BİTİR** butonuyla bitirilir, skorlar tarayıcıda saklandığı için sayfa kapansa da kaybolmaz.

## Nasıl Çalıştırılır

> ⚠️ **Önemli:** `arkaplan.png` ve `images.jpg` dosyaları, `proje.java` (veya derlenmiş `.class`/`.jar` dosyası) ile **aynı klasörde** olmalı. Kod bu görselleri dosya adıyla, çalışma dizininden okuyor; farklı bir klasöre taşırsan resimler görünmez.

### Kaynaktan çalıştırma
```bash
javac proje.java
java proje
```
Bu komutları, üç dosyanın da (`proje.java`, `arkaplan.png`, `images.jpg`) bulunduğu klasörde çalıştır.

### Gereksinimler
- Java Development Kit (JDK) 8 veya üzeri

## Dosyalar
- `proje.java` — oyunun kaynak kodu
- `arkaplan.png` — arka plan görseli
- `images.jpg` — köstebek görseli

## Ekranlar
- **Ana Ekran:** İsim girme ve "OYUNU BAŞLAT" / "İSTATİSTİK" seçenekleri
- **Oyun Ekranı:** 3x3 ızgarada beliren köstebeğe tıklayarak skor toplama
- **İstatistik Ekranı:** Önceki oyuncuların skorlarını görüntüleme ve silme
