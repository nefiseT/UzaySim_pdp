package com.uzaysimulasyonu.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class UzayAraci {

    public enum Durum {
        BEKLIYOR, YOLDA, VARDI, IMHA
    }

    private String isim;
    private String kalkisGezegeniAdi;
    private String varisGezegeniAdi;
    private Zaman kalkisTarihi; // (GG.AA.YYYY)
    private int mesafeSaat; // Toplam yolculuk süresi
    private List<Kisi> yolcular = new CopyOnWriteArrayList<>();
    private Durum durum;
    private int kalanMesafeSaat;
    private Gezegen bulunduguGezegen;

    public UzayAraci(String isim, String kalkisGezegeniAdi, String varisGezegeniAdi, String kalkisTarihiStr, int mesafeSaat) {
        this.isim = isim;
        this.kalkisGezegeniAdi = kalkisGezegeniAdi;
        this.varisGezegeniAdi = varisGezegeniAdi;
        this.kalkisTarihi = Zaman.parseTarih(kalkisTarihiStr);
        this.mesafeSaat = mesafeSaat;
        this.durum = Durum.BEKLIYOR;
        this.kalanMesafeSaat = mesafeSaat;
        this.bulunduguGezegen = null; // Simülasyon'da güncellenecek değişken
    }

    public void yolcuEkle(Kisi kisi) {
        this.yolcular.add(kisi);
    }

    public void yolcuOmurAzalt() {
        if (durum == Durum.IMHA) return;

        boolean enAzBirCanliVar = false;
        for (Kisi kisi : yolcular) {
            kisi.omurAzalt();
            if (kisi.isAktif()) {
                enAzBirCanliVar = true;
            }
        }

        if (!enAzBirCanliVar && !yolcular.isEmpty()) {
            imhaEt();
        }
    }

    public void imhaEt() {
         if (this.durum != Durum.IMHA) {
            System.out.println("!!! UYARI: " + isim + " uzay aracı imha edildi (Sebep: Tüm yolcular öldü veya kritik hata). !!!");
            this.durum = Durum.IMHA;
            this.kalanMesafeSaat = 0;
            if (bulunduguGezegen != null) {
                 bulunduguGezegen.removeArac(this);
            }
            this.bulunduguGezegen = null; // Mantıksal olarak bir yerde değil
         }
    }

    public int getCanliYolcuSayisi() {
        if (durum == Durum.IMHA) return 0;
        int count = 0;
        for (Kisi kisi : yolcular) {
            if (kisi.isAktif()) {
                count++;
            }
        }
        return count;
    }

    // Araç kalkış işlemi
    public void kalkisYap(Gezegen kalkisGezegeni) {
        if (this.durum == Durum.BEKLIYOR && kalkisGezegeni != null) {
            System.out.println("--> Kalkış: " + isim + ", Gezegen: " + kalkisGezegeni.getIsim() + ", Hedef: " + varisGezegeniAdi + ", Tarih: " + kalkisGezegeni.getMevcutZaman().getTarihString());
            this.durum = Durum.YOLDA;
            kalkisGezegeni.removeArac(this);
            this.bulunduguGezegen = null;
        }
    }

    // Araç yoldayken zamanı ilerletir (kalan süreyi azaltır)
    public void yoldaIlerle() {
        if (this.durum == Durum.YOLDA) {
            this.kalanMesafeSaat--;
        }
    }

    public void varisYap(Gezegen varisGezegeni) {
        if (this.durum == Durum.YOLDA && varisGezegeni != null) {
            System.out.println("--> Varış : " + isim + ", Gezegen: " + varisGezegeni.getIsim() + ", Tarih: " + varisGezegeni.getMevcutZaman().getTamZamanString());
            this.durum = Durum.VARDI;
            this.kalanMesafeSaat = 0;
            this.bulunduguGezegen = varisGezegeni;
            varisGezegeni.addArac(this);
        }
    }

    public Zaman hesaplaTahminiVarisZamani(Gezegen varisGezegeni) {
        if (durum == Durum.IMHA || durum == Durum.VARDI || varisGezegeni == null) {
            return null;
        }

        try {
            return varisGezegeni.getMevcutZaman().saatIlerle(this.kalanMesafeSaat);

        } catch (Exception e) {
            // Hata durumunu loglanır, program çalışmaya devam eder
            return null;
        }
    }

    // --- Getters ---
    public String getIsim() { return isim; }
    public Durum getDurum() { return durum; }
    public String getBulunduguYerAdi() {
        if (durum == Durum.IMHA) return "YOK";
        if (durum == Durum.YOLDA) return "YOLDA";
        if (bulunduguGezegen != null) return bulunduguGezegen.getIsim();
        return "Bilinmiyor";
    }
    public String getVarisGezegeniAdi() { return varisGezegeniAdi; }
    public int getKalanMesafeSaat() { return kalanMesafeSaat; }
    public Zaman getKalkisTarihi() { return kalkisTarihi; }
    public Gezegen getBulunduguGezegen() { return bulunduguGezegen; }
    public String getKalkisGezegeniAdi() { return kalkisGezegeniAdi; }

    public List<Kisi> getYolcular() { return new ArrayList<>(yolcular); }

    public void setBulunduguGezegen(Gezegen gezegen) {
        this.bulunduguGezegen = gezegen;
    }

    @Override
    public String toString() {
        return "UzayAraci{" + isim + ", Durum=" + durum + ", Yer=" + getBulunduguYerAdi() + '}';
    }
}