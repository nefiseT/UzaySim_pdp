package com.uzaysimulasyonu.util;

import com.uzaysimulasyonu.model.Gezegen;
import com.uzaysimulasyonu.model.Kisi;
import com.uzaysimulasyonu.model.UzayAraci;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DosyaOkuma {

    public static List<Kisi> okuKisiler(String dosyaYolu) {
        List<Kisi> kisiler = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(dosyaYolu))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                satir = satir.trim();
                if (satir.isEmpty() || satir.startsWith("#")) continue; // Boş satırları veya yorumları atlar

                String[] parcalar = satir.split("#");
                if (parcalar.length == 4) {
                    try {
                        String isim = parcalar[0].trim();
                        int yas = Integer.parseInt(parcalar[1].trim());
                        int kalanOmur = Integer.parseInt(parcalar[2].trim());
                        String aracAdi = parcalar[3].trim();
                        kisiler.add(new Kisi(isim, yas, kalanOmur, aracAdi));
                    } catch (NumberFormatException e) {
                        System.err.println("Kişi okuma hatası (sayısal format): " + satir + " - " + e.getMessage());
                    } catch (Exception e) {
                         System.err.println("Kişi okuma hatası (genel): " + satir + " - " + e.getMessage());
                    }
                } else {
                    System.err.println("Geçersiz kişi formatı: " + satir);
                }
            }
        } catch (IOException e) {
            System.err.println("Kisiler.txt dosyası okunamadı: " + e.getMessage());
        }
        return kisiler;
    }

    public static List<UzayAraci> okuAraclar(String dosyaYolu) {
        List<UzayAraci> araclar = new ArrayList<>();
         try (BufferedReader br = new BufferedReader(new FileReader(dosyaYolu))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                 satir = satir.trim();
                 if (satir.isEmpty() || satir.startsWith("#")) continue;

                String[] parcalar = satir.split("#");
                if (parcalar.length == 5) {
                     try {
                        String aracAdi = parcalar[0].trim();
                        String kalkisGezegen = parcalar[1].trim();
                        String varisGezegen = parcalar[2].trim();
                        String kalkisTarihi = parcalar[3].trim(); // GG.AA.YYYY
                        int mesafe = Integer.parseInt(parcalar[4].trim());
                        araclar.add(new UzayAraci(aracAdi, kalkisGezegen, varisGezegen, kalkisTarihi, mesafe));
                    } catch (NumberFormatException e) {
                        System.err.println("Araç okuma hatası (sayısal format): " + satir + " - " + e.getMessage());
                    } catch (Exception e) {
                         System.err.println("Araç okuma hatası (genel): " + satir + " - " + e.getMessage());
                    }
                } else {
                    System.err.println("Geçersiz araç formatı: " + satir);
                }
            }
        } catch (IOException e) {
            System.err.println("Araclar.txt dosyası okunamadı: " + e.getMessage());
        }
        return araclar;
    }

     public static List<Gezegen> okuGezegenler(String dosyaYolu) {
        List<Gezegen> gezegenler = new ArrayList<>();
         try (BufferedReader br = new BufferedReader(new FileReader(dosyaYolu))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                 satir = satir.trim();
                 if (satir.isEmpty() || satir.startsWith("#")) continue;

                String[] parcalar = satir.split("#");
                if (parcalar.length == 3) {
                     try {
                        String gezegenAdi = parcalar[0].trim();
                        int gunUzunlugu = Integer.parseInt(parcalar[1].trim());
                        String tarih = parcalar[2].trim(); // GG.AA.YYYY
                        gezegenler.add(new Gezegen(gezegenAdi, gunUzunlugu, tarih));
                    } catch (NumberFormatException e) {
                        System.err.println("Gezegen okuma hatası (sayısal format): " + satir + " - " + e.getMessage());
                    } catch (Exception e) {
                         System.err.println("Gezegen okuma hatası (genel): " + satir + " - " + e.getMessage());
                    }
                } else {
                    System.err.println("Geçersiz gezegen formatı: " + satir);
                }
            }
        } catch (IOException e) {
            System.err.println("Gezegenler.txt dosyası okunamadı: " + e.getMessage());
        }
        return gezegenler;
    }
}