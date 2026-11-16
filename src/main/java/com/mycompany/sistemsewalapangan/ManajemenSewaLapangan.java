
package com.mycompany.sistemsewalapangan;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.File;
import java.io.FileWriter;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.Scanner;

public class ManajemenSewaLapangan {

    private FasilitasUmum fasilitas;

    private ArrayList<Lapangan> daftarLapangan;
    private HashMap<String, Pelanggan> daftarPelanggan;

  
    private TransaksiPenyewaan transaksi;

  
    private final String FILE_DATA = "data_sewa.dat";
    private final String FILE_LOG = "riwayat_sewa.txt";

    
    public ManajemenSewaLapangan() {
        fasilitas = new FasilitasUmum();
        daftarLapangan = new ArrayList<>();
        daftarPelanggan = new HashMap<>();
        transaksi = new TransaksiPenyewaan();
    }

    
    public void tambahLapangan(Lapangan lapangan) {
        daftarLapangan.add(lapangan);

        System.out.println("Lapangan berhasil ditambahkan!");

        tulisLog("Penyewaan lapangan ditambahkan: "
                + lapangan.getNamaPenyewa());
    }

    public void tampilkanLapangan() {
        System.out.println("\n=== DAFTAR LAPANGAN ===");

        if (daftarLapangan.isEmpty()) {
            System.out.println("Belum ada data lapangan.");
            return;
        }

        for (int i = 0; i < daftarLapangan.size(); i++) {
            System.out.println("\nNomor Lapangan: " + (i + 1));
            daftarLapangan.get(i).tampilkanInfo();
            System.out.println("-------------------------");
        }
    }

    
    public Lapangan cariLapangan(int nomor)
            throws DataPenyewaanException {

        if (nomor < 1 || nomor > daftarLapangan.size()) {
            throw new DataPenyewaanException(
                    "Nomor lapangan tidak ditemukan!");
        }

        return daftarLapangan.get(nomor - 1);
    }

    
    public void tambahPelanggan(Pelanggan pelanggan)
            throws DataPenyewaanException {

        if (daftarPelanggan.containsKey(pelanggan.getId())) {
            throw new DataPenyewaanException(
                    "ID pelanggan sudah terdaftar!");
        }

        daftarPelanggan.put(pelanggan.getId(), pelanggan);

        System.out.println("Pelanggan berhasil ditambahkan!");

        tulisLog("Pelanggan ditambahkan: "
                + pelanggan.getNama()
                + " (ID: " + pelanggan.getId() + ")");
    }

    
    public void tampilkanPelanggan() {
        System.out.println("\n=== DAFTAR PELANGGAN ===");

        if (daftarPelanggan.isEmpty()) {
            System.out.println("Belum ada data pelanggan.");
            return;
        }

        for (Pelanggan pelanggan : daftarPelanggan.values()) {
            pelanggan.tampilkanInfo();
            System.out.println("-------------------------");
        }
    }

   
    public Pelanggan cariPelanggan(String id)
            throws DataPenyewaanException {

        if (!daftarPelanggan.containsKey(id)) {
            throw new DataPenyewaanException(
                    "Pelanggan tidak ditemukan!");
        }

        return daftarPelanggan.get(id);
    }

    public void tampilkanFasilitas() {
        fasilitas.tampilkanFasilitas();
    }

    public void jalankanTransaksi(String id, int nomor)
            throws DataPenyewaanException {

        Pelanggan pelanggan = cariPelanggan(id);
        Lapangan lapangan = cariLapangan(nomor);

        transaksi.prosesTransaksi(pelanggan, lapangan);

        tulisLog("Transaksi berhasil: "
                + pelanggan.getNama()
                + " - " + lapangan.getNamaPenyewa());
    }

    public int jumlahLapangan() {
        return daftarLapangan.size();
    }

    public int jumlahPelanggan() {
        return daftarPelanggan.size();
    }

    public void tampilkanSemuaFasilitas() {

        if (daftarLapangan.isEmpty()) {
            System.out.println("Belum ada data lapangan.");
            return;
        }

        for (Lapangan lapangan : daftarLapangan) {

            System.out.println("\nPenyewa: "
                    + lapangan.getNamaPenyewa());

            lapangan.tampilkanFasilitas();

            if (lapangan instanceof DapatDiPesan) {
                DapatDiPesan pesanan =
                        (DapatDiPesan) lapangan;

                pesanan.prosesPemesanan();
            }

            if (lapangan instanceof DapatDiberiDiskon) {
                DapatDiberiDiskon diskon =
                        (DapatDiberiDiskon) lapangan;

                diskon.tampilkanDiskon();
            }
        }
    }

    public void tulisLog(String aktivitas) {

        FileWriter writer = null;

        try {
            writer = new FileWriter(FILE_LOG, true);

            writer.write(aktivitas
                    + System.lineSeparator());

            System.out.println("[LOG] Aktivitas berhasil dicatat.");

        } catch (IOException e) {

            System.out.println("Gagal menulis log: "
                    + e.getMessage());

        } finally {

            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.out.println("Gagal menutup file log.");
                }
            }
        }
    }

    public void bacaLog() {

        File file = new File(FILE_LOG);

        if (!file.exists()) {
            System.out.println("File riwayat belum tersedia.");
            return;
        }

        try {
            Scanner pembaca = new Scanner(file);

            System.out.println("\n=== RIWAYAT AKTIVITAS ===");

            if (!pembaca.hasNextLine()) {
                System.out.println("Riwayat masih kosong.");
            }

            while (pembaca.hasNextLine()) {
                System.out.println(pembaca.nextLine());
            }

            pembaca.close();

        } catch (IOException e) {

            System.out.println("Gagal membaca log: "
                    + e.getMessage());
        }
    }

    public void simpanData() {

        try {
            FileOutputStream file =
                    new FileOutputStream(FILE_DATA);

            ObjectOutputStream output =
                    new ObjectOutputStream(file);

            output.writeObject(daftarLapangan);
            output.writeObject(daftarPelanggan);

            output.close();

            System.out.println("\n=== SERIALIZATION ===");
            System.out.println("Data berhasil disimpan!");
            System.out.println("File: " + FILE_DATA);
            System.out.println("Jumlah lapangan: "
                    + daftarLapangan.size());
            System.out.println("Jumlah pelanggan: "
                    + daftarPelanggan.size());

            tulisLog("Serialization: data berhasil disimpan.");

        } catch (IOException e) {

            System.out.println("Gagal menyimpan data: "
                    + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void muatData() {

        File file = new File(FILE_DATA);

        if (!file.exists()) {
            System.out.println("File data belum tersedia.");
            return;
        }

        try {
            FileInputStream fileInput =
                    new FileInputStream(FILE_DATA);

            ObjectInputStream input =
                    new ObjectInputStream(fileInput);

            daftarLapangan =
                    (ArrayList<Lapangan>) input.readObject();

            daftarPelanggan =
                    (HashMap<String, Pelanggan>) input.readObject();

            input.close();

            System.out.println("\n=== DESERIALIZATION ===");
            System.out.println("Data berhasil dimuat kembali!");
            System.out.println("Jumlah lapangan: "
                    + daftarLapangan.size());
            System.out.println("Jumlah pelanggan: "
                    + daftarPelanggan.size());

            tulisLog("Deserialization: data berhasil dimuat.");

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Gagal memuat data: "
                    + e.getMessage());
        }
    }
}
