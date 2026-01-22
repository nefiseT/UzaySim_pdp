Yazacağınız Eclipse projesi Java dilinde ve konsol uygulaması olmalıdır. İnsanların uzay araçlarında bir
gezegenden bir başka gezegene seyahat ettikleri bir uygulama tasarlanacak. Uygulama çalıştığında
kişileri, Kisiler.txt dosyasından okuyacaktır, format aşağıda verilmiştir. Kalan ömür saat cinsindendir.
Kalan ömür sıfıra eriştiğinde kişi ölür ve nüfus sayımına dahil edilmez.
isim#yas#kalan_omur#bulundugu_uzay_aracı_adi ====> Ahmet#25#8500#A
Uzay araçları, Araclar.txt dosyasından okunacaktır. Format aşağıda verilmiştir. Uzay aracının
bulunduğu gezegenin tarihi, aracın çıkış tarihine eşit olduğunda uzay aracı gezegenden hareket
edecektir. Bir uzay aracındaki bütün kişiler ölürse uzay aracı da imha olacaktır. Ekrandaki listede
görünecek ama durumu İMHA olarak yazacaktır.
Uzay_araci_adi#cikis_gezegeni#varis_gezegeni#cikis_tarihi#mesafe_saat_olarak => A#X#Y#3.11.2022#580
Gezegenler, Gezegenler.txt dosyasından okunacaktır. Format aşağıda verilmiştir. Her gezegende
zaman farklıdır dolayısıyla bir gün kaç saatten oluştuğu ve gezegendeki tarih dosyadan okunmalıdır.
Gezegen_Adi#Gunun_kac_saat_oldugu#Gezegendeki_tarih ====> X#24#5.10.2020
Program başladığında ekranda aşağıdaki formatta bilgiler yazılmalıdır. (Bilgiler rastgele yazılmıştır.
Yukarıdaki veriler ile bağlantılı değildir.) Bu bilgiler bir döngü içerisinde ekran temizlenerek sürekli
güncellenmelidir. Döngünün 1 iterasyonunun tamamlanması programda 1 saat geçti şeklinde
düşünülecektir. Program başladığında her gezegendeki saat 00:00 olarak başlayacaktır. Uzay
araçlarının çıkış tarihlerinde saat olmadığı için ilgili tarih girdiği gibi uzay aracı seyahate başlamalıdır.
Uzay aracı hangi gezegende ise içindeki yolcular o gezegendeki nüfusa dahil edilir. Uzay aracı yolda
ise içindeki yolcular hiçbir gezegene dahil edilmeyecektir. Tüm uzay araçları hedeflerine vardığında
program tamamlanacak ve gezegenlerdeki son durum yine ekrana yazılacaktır. Dolayısıyla program
bittiğinde tüm uzay araçların hedefe kalan saati 0 olmalıdır. Hedefe varacağı tarih, varacağı gezegenin
tarih dilimine göre yazmalıdır. Aşağıdaki format birebir aynı olacak şekilde ekranda görünmelidir.
IMHA olan araçların Hedefe kalan saat ile Hedefe varacağı tarih -- şeklinde yazılmalıdır.
Kullanılacak araç, yöntem ve kütüphaneler serbest olmakla birlikte minimum aşağıdaki sınıf
hiyerarşisi sağlanmalıdır. Program tam olarak nesne yönelimli ve modüler yapılmalıdır.