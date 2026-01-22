package com.uzaysimulasyonu.core;

import com.uzaysimulasyonu.model.Gezegen;
import com.uzaysimulasyonu.model.Kisi;
import com.uzaysimulasyonu.model.UzayAraci;
import com.uzaysimulasyonu.model.Zaman;
import com.uzaysimulasyonu.util.DosyaOkuma;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Simulasyon {

    private List<Gezegen> gezegenler;
    private List<UzayAraci> uzayAraclari;
    private Map<String, Gezegen> gezegenMap;
    private Map<String, UzayAraci> aracMap;

    private boolean simulasyonBitti = false;
    private long gecenToplamSaat = 0; // Simülasyonun başlangıcından beri geçen saat

    // --- OPTIMIZASYON AYARI ---
    // Ekranın ne sıklıkla güncelleneceğini belirler (saat cinsinden).
    // Daha büyük değer = daha hızlı simülasyon, daha az görsel güncelleme.
    // Ekranda yazdırmak için saat aralığı, daha hızlı olması için değer artırılabilir
    private static final long EKRAN_GUNCELLEME_ARALIGI = 1;
    private long sonrakiEkranGuncellemeZamani = 0;

    public Simulasyon() {
        gezegenMap = new HashMap<>();
        aracMap = new HashMap<>();
    }

    public boolean yukle(String kisilerDosya, String araclarDosya, String gezegenlerDosya) {
        System.out.println("Veriler yükleniyor...");
        gezegenler = DosyaOkuma.okuGezegenler(gezegenlerDosya);
        uzayAraclari = DosyaOkuma.okuAraclar(araclarDosya);
        List<Kisi> tumKisiler = DosyaOkuma.okuKisiler(kisilerDosya); // Geçici liste olusturulur

        if (gezegenler.isEmpty()) {
             System.err.println("HATA: Gezegen verisi bulunamadı veya okunamadı.");
             return false;
        }
         if (uzayAraclari.isEmpty()) {
             System.err.println("HATA: Uzay aracı verisi bulunamadı veya okunamadı.");
             return false;
         }
         if (tumKisiler.isEmpty()) {
             System.out.println("UYARI: Hiç kişi verisi bulunamadı.");
         }

        // Haritaları doldur (Hızlı erişim için)
        gezegenler.forEach(g -> gezegenMap.put(g.getIsim(), g));
        uzayAraclari.forEach(a -> aracMap.put(a.getIsim(), a));

        // Kişileri uzay araçlarına ata
        for (Kisi kisi : tumKisiler) {
            UzayAraci arac = aracMap.get(kisi.getBulunduguUzayAraciAdi());
            if (arac != null) {
                // İmha olmuş araca yolcu eklemeye çalışma
                if (arac.getDurum() != UzayAraci.Durum.IMHA) {
                     arac.yolcuEkle(kisi);
                }
            } else {
                System.err.println("Uyarı: Kişi '" + kisi.getIsim() + "' için belirtilen araç (" + kisi.getBulunduguUzayAraciAdi() + ") bulunamadı.");
            }
        }

        // Uzay araçlarını başlangıç gezegenlerine yerleştir
        for (UzayAraci arac : uzayAraclari) {
            // Eğer araç okuma sırasında bir hata nedeniyle oluşmadıysa veya imha olduysa atla
             if (arac == null || arac.getDurum() == UzayAraci.Durum.IMHA) continue;

            Gezegen kalkisGezegeni = gezegenMap.get(arac.getKalkisGezegeniAdi());
            if (kalkisGezegeni != null) {
                // Aracı gezegene bağlar ve gezegenin listesine ekler
                arac.setBulunduguGezegen(kalkisGezegeni);
                kalkisGezegeni.addArac(arac);
            } else {
                System.err.println("HATA: Araç '" + arac.getIsim() + "' için belirtilen kalkış gezegeni (" + arac.getKalkisGezegeniAdi() + ") bulunamadı! Araç imha ediliyor.");
                 arac.imhaEt();
            }
        }
         System.out.println("Simülasyon verileri başarıyla yüklendi.");
         return true;
    }

    public void baslat() {
        if (gezegenler == null || uzayAraclari == null || gezegenMap.isEmpty()) {
            System.err.println("Simülasyon başlatılamadı. Yükleme başarısız veya veri eksik.");
            return;
        }

        System.out.println("Simülasyon başlatıldı... (Ekran Güncelleme Aralığı: " + EKRAN_GUNCELLEME_ARALIGI + " saat)");
        sonrakiEkranGuncellemeZamani = 0;

        while (!simulasyonBitti) {
            adimAt();
            gecenToplamSaat++;


            if (gecenToplamSaat >= sonrakiEkranGuncellemeZamani || isBitti()) {
                ekranGuncelle();
                sonrakiEkranGuncellemeZamani += EKRAN_GUNCELLEME_ARALIGI;
            }

            if (isBitti()) {
                simulasyonBitti = true;
                System.out.println("\n============================================================");
                System.out.println("=== TÜM AKTİF UZAY ARAÇLARI HEDEFLERİNE ULAŞTI ===");
                System.out.println("===                 SİMÜLASYON TAMAMLANDI              ===");
                System.out.println("===             TOPLAM GEÇEN SÜRE: " + gecenToplamSaat + " saat            ===");
                System.out.println("============================================================");
            }
        }
    }

    // Simülasyonun bir saatlik adımını ilerletir
    private void adimAt() {
        // 1. Tüm gezegenlerin zamanını ilerlet
        for (Gezegen gezegen : gezegenler) {
            gezegen.zamanIlerle();
        }

        // 2. Tüm uzay araçlarının durumunu günceller
        for (UzayAraci arac : uzayAraclari) {
             arac.yolcuOmurAzalt();

             if (arac.getDurum() == UzayAraci.Durum.IMHA) {
                 continue;
             }

            switch (arac.getDurum()) {
                case BEKLIYOR:
                    Gezegen kalkisGezegeni = arac.getBulunduguGezegen(); // Bekleyen araç bir gezegendedir
                     if (kalkisGezegeni != null && arac.getKalkisTarihi() != null) {
                         // Kalkış gezegeninin mevcut tarihi, aracın kalkış tarihine eşit veya büyükse, sadece tarih kısmını karşılaştırıyoruz (compareDateTo)
                         if (kalkisGezegeni.getMevcutZaman().compareDateTo(arac.getKalkisTarihi()) >= 0) {
                             // Varış gezegeninin var olup olmadığını kontrol eder
                             Gezegen varisGezegeni = gezegenMap.get(arac.getVarisGezegeniAdi());
                             if (varisGezegeni != null) {
                                 arac.kalkisYap(kalkisGezegeni);
                                  arac.yoldaIlerle();
                             } else {
                                System.err.println("HATA: Araç '" + arac.getIsim() + "' için varış gezegeni '" + arac.getVarisGezegeniAdi() + "' bulunamadı! Araç imha ediliyor.");
                                arac.imhaEt(); // Varış yeri yoksa imha et
                             }
                         }
                     } else if(kalkisGezegeni == null){
                         // Bu durum normalde olmamalı ama olursa aracı imha et
                         System.err.println("HATA: BEKLIYOR durumundaki araç '" + arac.getIsim() + "' bir gezegende değil! Araç imha ediliyor.");
                         arac.imhaEt();
                     }
                    break;

                case YOLDA:
                    arac.yoldaIlerle();
                    // Kalan mesafe 0 veya altına indiyse varış durumu
                    if (arac.getKalanMesafeSaat() <= 0) {
                        Gezegen varisGezegeni = gezegenMap.get(arac.getVarisGezegeniAdi());
                        if (varisGezegeni != null) {
                            arac.varisYap(varisGezegeni);
                        } else {
                             // Bu durum normalde kalkış kontrolünde yakalanmalı ama yine de kontrol edelim.
                             System.err.println("HATA: Yoldaki araç '" + arac.getIsim() + "' için varış gezegeni '" + arac.getVarisGezegeniAdi() + "' bulunamadı! Araç kayboldu/imha edildi.");
                             arac.imhaEt();
                        }
                    }
                    break;

                case VARDI:
                    // Araç vardıysa bu adımda ek bir şey yapmasına gerek yok.
                    // Yolcuların ömrü hala azalmaya devam eder (gezegenin zamanına göre).
                    break;
                // IMHA durumu
            }
        }
    }

    // Simülasyonun bitip bitmediğini kontrol eder
    // Aktif (imha olmayan) hiçbir araç BEKLIYOR veya YOLDA değilse biter.
    private boolean isBitti() {
        for (UzayAraci arac : uzayAraclari) {
            // İmha olmamış ve hala hedefine varmamış bir araç varsa bitmemiştir.
            if (arac.getDurum() == UzayAraci.Durum.BEKLIYOR || arac.getDurum() == UzayAraci.Durum.YOLDA) {
                return false;
            }
        }
        return true;
    }

     private void ekranGuncelle() { 
        konsoluTemizle();  // HEer güncelleme öncesi ekranı temizler.

        System.out.println("#################### SİMÜLASYON DURUMU (Saat: " + gecenToplamSaat + ") ####################");
        System.out.println("\n=== Gezegen Durumları ===");
        System.out.printf("%-12s | %-10s | %-5s | %-5s\n", "Gezegen Adı", "Tarih", "Saat", "Nüfus");
        System.out.println("-------------+------------+-------+-------");

        for (Gezegen gezegen : gezegenler) {
            System.out.printf("%-12s | %s | %s | %-5d\n",
                    gezegen.getIsim(),
                    gezegen.getMevcutZaman().getTarihString(),
                    gezegen.getMevcutZaman().getSaatString(),
                    gezegen.getNufus());
        }

        System.out.println("\n=== Uzay Aracı Durumları ===");
        System.out.printf("%-10s | %-8s | %-15s | %-8s | %-12s | %-18s | %-20s\n",
                "Araç Adı", "Durum", "Bulunduğu Yer", "Yolcu S.", "Hedef", "Hedefe Kalan Saat", "Tahmini Varış Tarihi");
        System.out.println("-----------+----------+-----------------+----------+--------------+--------------------+---------------------");

        for (UzayAraci arac : uzayAraclari) {
            String kalanSaatStr;
            String tahminiVarisStr;
            String bulunduguYer = arac.getBulunduguYerAdi();

            if (arac.getDurum() == UzayAraci.Durum.IMHA) {
                kalanSaatStr = "--";
                tahminiVarisStr = "--";
            } else if (arac.getDurum() == UzayAraci.Durum.VARDI) {
                 kalanSaatStr = "0";
                 // Vardığı gezegenin o anki zamanını gösterir
                 tahminiVarisStr = arac.getBulunduguGezegen() != null ? arac.getBulunduguGezegen().getMevcutZaman().getTamZamanString() : "HATA";
            } else { // BEKLIYOR veya YOLDA durumu
                kalanSaatStr = String.valueOf(arac.getKalanMesafeSaat());
                Gezegen varisGezegeni = gezegenMap.get(arac.getVarisGezegeniAdi());

                Zaman tahminiVaris = (varisGezegeni != null) ? arac.hesaplaTahminiVarisZamani(varisGezegeni) : null;
                tahminiVarisStr = (tahminiVaris != null) ? tahminiVaris.getTamZamanString() : "HESAPLANAMADI";
            }

            System.out.printf("%-10s | %-8s | %-15s | %-8d | %-12s | %-18s | %-20s\n",
                    arac.getIsim(),
                    arac.getDurum(),
                    bulunduguYer, // Hesaplanan değişkeni kullanır
                    arac.getCanliYolcuSayisi(),
                    arac.getVarisGezegeniAdi(),
                    kalanSaatStr,
                    tahminiVarisStr);
        }
         System.out.println("-----------------------------------------------------------------------------------------------------------------------");
    }

     private void konsoluTemizle() {
         try {
             String operatingSystem = System.getProperty("os.name").toLowerCase();

             if (operatingSystem.contains("win")) {
                 new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
             } else {
                  System.out.print("\033[H\033[2J");
                  System.out.flush();
             }
         } catch (IOException | InterruptedException | SecurityException ex) {
              for (int i = 0; i < 10; ++i) System.out.println();
         }
     }
}