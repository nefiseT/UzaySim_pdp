package com.uzaysimulasyonu.model;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList; // Eş zamanlılık sorunları için

public class Gezegen {
    private String isim;
    private int gunUzunlugu; // Saat cinsinden (Bu bilgi Zaman sınıfında doğrudan kullanılmıyor ama referans için tutulabilir)
    private Zaman mevcutZaman;
    // Gezegende bulunan (dock etmiş) uzay araçları
    private final List<UzayAraci> dockedAraclar = new CopyOnWriteArrayList<>();

    public Gezegen(String isim, int gunUzunlugu, String baslangicTarihi) {
        this.isim = isim;
        this.gunUzunlugu = gunUzunlugu; // Bilgi olarak saklanır
        this.mevcutZaman = new Zaman(baslangicTarihi);
    }

    // Gezegenin saatini 1 saat ilerletir
    public void zamanIlerle() {
        // Zaman nesnesi kendi içindeki LocalDateTime ile ilerlemeyi doğru yapar
        this.mevcutZaman.saatIlerle();
    }

    // Gezegendeki toplam canlı nüfusu hesaplar
    public int getNufus() {
        int toplamNufus = 0;
        for (UzayAraci arac : dockedAraclar) {
            // İmha olmamış araçların canlı yolcularını say
            if (arac.getDurum() != UzayAraci.Durum.IMHA) {
                 toplamNufus += arac.getCanliYolcuSayisi();
            }
        }
        return toplamNufus;
    }

    // Gezegene araç ekler (varışta veya başlangıçta)
    public void addArac(UzayAraci arac) {
        if (!dockedAraclar.contains(arac)) {
             dockedAraclar.add(arac);
        }
    }

    // Araç gezegenden ayrıldığında (kalkış veya imha) kaldırır
    public void removeArac(UzayAraci arac) {
        dockedAraclar.remove(arac);
    }

    // --- Getters ---
    public String getIsim() {
        return isim;
    }

    public int getGunUzunlugu() {
        return gunUzunlugu;
    }

    public Zaman getMevcutZaman() {
        return mevcutZaman;
    }

    // Dışarıya değiştirilemez liste vermek daha güvenlidir
    public List<UzayAraci> getDockedAraclar() {
        return Collections.unmodifiableList(dockedAraclar);
    }

    @Override
    public String toString() {
        return "Gezegen{" +
               "isim='" + isim + '\'' +
               ", mevcutZaman=" + mevcutZaman.getTamZamanString() +
               ", nufus=" + getNufus() +
               '}';
    }
}