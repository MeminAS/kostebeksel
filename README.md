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
- **İstatistik Ekranı:** Önceki oyuncuların skorlarını görüntüleme ve silme (webde en yüksek skorlar sıralı)

## Kurallar (web sürümü)
- Sadece köstebeğe vur. Köstebeğin yanında başka hayvanlar da çıkar (🐰 🐱 🐥 🐸 🐶 🐷).
- Başka bir hayvana basarsan **oyunu kaybedersin**; o ana kadarki skorun kaydedilir.
- Skor arttıkça ekrandaki diğer hayvan sayısı artar: 5 skora kadar 1, 15'e kadar 2, sonra 3.

## Herkese açık istatistik (web sürümü)
Web sürümü skorları ortak bir tabloya gönderebilir; böylece oyunu açan herkes aynı listeyi görür
(en iyi 20 skor, toplam oyun sayısı ve en yüksek skor). Bunun için ücretsiz bir
**Firebase Realtime Database** kullanılır. Adres girilmezse oyun eskisi gibi skorları sadece o cihazda tutar.

Kurulum (bir kerelik):
1. [console.firebase.google.com](https://console.firebase.google.com) adresinde Google hesabınla yeni bir proje oluştur.
2. **Build > Realtime Database > Create Database** de, konum olarak `europe-west1` seç, "locked mode" ile başlat.
3. **Rules** sekmesine aşağıdaki kuralları yapıştır ve **Publish** de:
   ```json
   {
     "rules": {
       "skorlar": {
         ".read": true,
         ".indexOn": ["skor"],
         "$id": {
           ".write": true,
           ".validate": "newData.hasChildren(['isim', 'skor', 'zaman']) && newData.child('isim').isString() && newData.child('isim').val().length <= 20 && newData.child('skor').isNumber() && newData.child('skor').val() >= 0 && newData.child('skor').val() <= 100000 && newData.child('zaman').isNumber()",
           "$diger": { ".validate": "$diger === 'isim' || $diger === 'skor' || $diger === 'zaman'" }
         }
       }
     }
   }
   ```
4. **Data** sekmesinin üstündeki veritabanı adresini kopyala (örnek: `https://kostebeksel-default-rtdb.europe-west1.firebasedatabase.app`)
   ve `docs/index.html` içindeki `ORTAK_SKOR_URL` satırına yapıştır, sonra değişikliği kaydedip gönder.

Notlar:
- Herkes sadece kendi cihazından gönderdiği skoru silebilir; listede kendi skorların sarı görünür.
- İnternet yokken biten oyunun skoru telefonda bekletilir ve bağlantı gelince gönderilir.
- Giriş sistemi olmadığı için adresi bilen biri tabloya elle sahte skor yazabilir; kurallar sadece biçimi kontrol eder.
- Java sürümü değişmedi: başka hayvan çıkmaz, skorları sadece açık olduğu sürece kendi içinde tutar.
