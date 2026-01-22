package com.uzaysimulasyonu.main;

import com.uzaysimulasyonu.core.Simulasyon;

public class Main {

    // Dosya yolları tanımlanır (veri dosyaları proje kök dizinine eklendi)
    private static final String KISILER_DOSYA = "Kisiler.txt";
    private static final String ARACLAR_DOSYA = "Araclar.txt";
    private static final String GEZEGENLER_DOSYA = "Gezegenler.txt";


    public static void main(String[] args) {
        System.out.println("Uzay Simülasyonu Başlatılıyor...");

        Simulasyon simulasyon = new Simulasyon();

        // Veriler yüklenir 
        boolean yuklemeBasarili = simulasyon.yukle(KISILER_DOSYA, ARACLAR_DOSYA, GEZEGENLER_DOSYA);

        if (yuklemeBasarili) {
            // Simülasyonu başlat
            simulasyon.baslat();
        } else {
             System.out.println("Veri yükleme hatası, simülasyon başlatılamadı.");
        }

         System.out.println("Simülasyon programı sona erdi.");
    }
}