package com.uzaysimulasyonu.model;

public class Kisi {
    private String isim;
    private int yas;
    private int kalanOmur; // Saat cinsinden
    private String bulunduguUzayAraciAdi;
    private boolean aktif; // Kişi hayatta mı?

    public Kisi(String isim, int yas, int kalanOmur, String bulunduguUzayAraciAdi) {
        this.isim = isim;
        this.yas = yas;
        this.kalanOmur = kalanOmur;
        this.bulunduguUzayAraciAdi = bulunduguUzayAraciAdi;
        this.aktif = true; // Başlangıçta herkes hayatta
    }

    // Kalan ömrü 1 saat azaltır
    public void omurAzalt() {
        if (aktif) {
            this.kalanOmur--;
            if (this.kalanOmur <= 0) {
                this.kalanOmur = 0;
                this.aktif = false;
            }
        }
    }

    public boolean isAktif() {
        return aktif;
    }

    public String getIsim() {
        return isim;
    }

    public int getYas() {
        return yas;
    }

    public int getKalanOmur() {
        return kalanOmur;
    }

    public String getBulunduguUzayAraciAdi() {
        return bulunduguUzayAraciAdi;
    }

    @Override
    public String toString() {
        return "Kisi{" +
               "isim='" + isim + '\'' +
               ", yas=" + yas +
               ", kalanOmur=" + kalanOmur +
               ", aktif=" + aktif +
               '}';
    }
}