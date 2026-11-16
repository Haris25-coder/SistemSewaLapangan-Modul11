
package com.mycompany.sistemsewalapangan;

public class Badminton extends Lapangan implements DapatDiPesan {

    private static final long serialVersionUID = 1L;

    private String tipeLapangan;

    public Badminton(String namaPenyewa, String tanggal,
                     int durasi, String tipeLapangan) {

        super(namaPenyewa, tanggal, durasi);
        this.tipeLapangan = tipeLapangan;
    }

    public String getTipeLapangan() {
        return tipeLapangan;
    }

    @Override
    public void tampilkanFasilitas() {
        System.out.println("Fasilitas Badminton: net dan raket.");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis   : Badminton");
        System.out.println("Tipe    : " + tipeLapangan);
        System.out.println("Harga   : Rp" + hitungHarga());
    }

    public int hitungHarga() {
        return getDurasi() * 50000;
    }

    @Override
    public void prosesPemesanan() {
        System.out.println("Pemesanan Badminton berhasil diproses.");
    }
}
