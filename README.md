# Köstebek Oyunu 🐹

### ▶️ [OYNA: meminas.github.io/kostebeksel](https://meminas.github.io/kostebeksel/)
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
