package com.uzaysimulasyonu.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;

public class Zaman implements Comparable<Zaman> {
    private LocalDateTime currentTime;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    // String'den (GG.AA.YYYY) Zaman nesnesi oluşturur, saat 00:00 başlar
    public Zaman(String dateString) {
        try {
            LocalDate date = LocalDate.parse(dateString, DATE_FORMATTER);
            this.currentTime = date.atStartOfDay(); // 00:00
        } catch (DateTimeParseException e) {
            System.err.println("Geçersiz tarih formatı: " + dateString + ". Beklenen format: dd.MM.yyyy");
            // Hata yönetimi: Varsayılan bir tarih ata
            this.currentTime = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        }
    }

    // LocalDateTime'dan Zaman nesnesi oluşturur (Optimize edilmiş tahmin için gerekli)
    // Bu constructor'ı private yapmak, Zaman nesnelerinin sadece belirli yollarla
    // (String'den veya copy metodu ile) oluşturulmasını sağlar.
    private Zaman(LocalDateTime dateTime) {
        this.currentTime = Objects.requireNonNull(dateTime, "LocalDateTime null olamaz");
    }

    // Zamanı 1 saat ilerletir (Simülasyonun ana adımı için)
    public void saatIlerle() {
        this.currentTime = this.currentTime.plusHours(1);
    }

    // Zamanı belirtilen saat kadar ilerletir ve YENİ bir Zaman nesnesi döndürür
    // (Optimize edilmiş tahmin hesaplaması için kullanılır, mevcut nesneyi değiştirmez)
    public Zaman saatIlerle(long hours) {
        return new Zaman(this.currentTime.plusHours(hours));
    }

    public String getTarihString() {
        return currentTime.format(DATE_FORMATTER);
    }

    public String getSaatString() {
        // Saati her zaman HH:00 formatında gösterir
        return String.format("%02d:00", currentTime.getHour());
    }

    public String getTamZamanString() {
        return currentTime.format(DATETIME_FORMATTER);
    }

    public LocalDateTime getCurrentTime() {
        return currentTime;
    }

    // Sadece tarih kısmını almak için
    public LocalDate getLocalDate() {
        return currentTime.toLocalDate();
    }

    // Zaman nesnesinin bir kopyasını oluşturur
    public Zaman copy() {
        // Yeni private constructor'ı kullanır
        return new Zaman(this.currentTime);
    }

    // İki Zaman nesnesini karşılaştırır (öncelik kuyruğu vb. için gerekebilir)
    @Override
    public int compareTo(Zaman other) {
        return this.currentTime.compareTo(other.currentTime);
    }

    // Sadece tarih kısımlarını karşılaştırır (kalkış kontrolü için)
    public int compareDateTo(Zaman other) {
        return this.getLocalDate().compareTo(other.getLocalDate());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Zaman zaman = (Zaman) o;
        return Objects.equals(currentTime, zaman.currentTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currentTime);
    }

    @Override
    public String toString() {
        // Genellikle tam zamanı göstermek kullanışlıdır
        return getTamZamanString();
    }

    // Statik yardımcı metod: String'i Zaman nesnesine çevirir
    public static Zaman parseTarih(String dateString) {
         try {
            LocalDate date = LocalDate.parse(dateString, DATE_FORMATTER);
            // Başlangıç constructor'ını kullanır (saat 00:00)
            return new Zaman(date.atStartOfDay());
        } catch (DateTimeParseException e) {
            System.err.println("Geçersiz tarih formatı: " + dateString + ". Beklenen format: dd.MM.yyyy");
            return null; // veya hata fırlat
        }
    }
}