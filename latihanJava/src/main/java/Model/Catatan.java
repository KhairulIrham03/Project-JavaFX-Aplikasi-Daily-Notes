package Model;

import java.time.LocalDate;

public class Catatan {
    private String judul;
    private String isi;
    private String kategori;
    private LocalDate tanggal;

    public Catatan(String judul, String isi, String kategori, LocalDate tanggal) {
        this.judul = judul;
        this.isi = isi;
        this.kategori = kategori;
        this.tanggal = tanggal;
    }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getIsi() { return isi; }
    public void setIsi(String isi) { this.isi = isi; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }
}
