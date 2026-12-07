
package com.mycompany.sistemsewalapangan;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SewaLapanganFX extends Application {

    private Stage stage;
    private ManajemenSewaLapangan sistem;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        sistem = new ManajemenSewaLapangan();

        tampilkanLogin();
        stage.setTitle("Sistem Sewa Lapangan");
        stage.show();
    }

    // SCENE 1: LOGIN
    private void tampilkanLogin() {
        Label judul = new Label("SISTEM SEWA LAPANGAN");
        judul.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label subjudul = new Label("Silakan login untuk melanjutkan");

        TextField username = new TextField();
        username.setPromptText("Username");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Label pesan = new Label();

        Button login = new Button("LOGIN");
        login.setMaxWidth(Double.MAX_VALUE);

        login.setOnAction(e -> {
            if (username.getText().equals("admin")
                    && password.getText().equals("12345")) {
                tampilkanDashboard();
            } else {
                pesan.setText("Username atau password salah!");
            }
        });

        password.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) {
                login.fire();
            }
        });

        VBox form = new VBox(12,
                judul, subjudul, username, password, login, pesan);

        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(30));
        form.setMaxWidth(350);

        VBox root = new VBox(form);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #eaf2f8;");

        Scene scene = new Scene(root, 800, 500);
        stage.setScene(scene);
    }

    // SCENE 2: DASHBOARD
    private void tampilkanDashboard() {
        Label judul = new Label("DASHBOARD SEWA LAPANGAN");
        judul.setStyle("-fx-font-size: 23px; -fx-font-weight: bold;");

        Label informasi = new Label("Selamat datang, Admin!");

        TextField nama = new TextField();
        nama.setPromptText("Nama penyewa");

        TextField tanggal = new TextField();
        tanggal.setPromptText("Tanggal sewa");

        TextField durasi = new TextField();
        durasi.setPromptText("Durasi (jam)");

        ComboBox<String> jenis = new ComboBox<>();
        jenis.getItems().addAll("Futsal", "Badminton");
        jenis.setPromptText("Pilih jenis lapangan");

        TextField detail = new TextField();
        detail.setPromptText("Ukuran futsal / tipe badminton");

        Button tambah = new Button("Tambah Penyewaan");
        Button keluar = new Button("Logout");

        TextArea hasil = new TextArea();
        hasil.setEditable(false);
        hasil.setPromptText("Daftar penyewaan akan tampil di sini.");

        tambah.setOnAction(e -> {
            try {
                String namaPenyewa = nama.getText().trim();
                String tanggalSewa = tanggal.getText().trim();
                String pilihan = jenis.getValue();
                String keterangan = detail.getText().trim();
                int lama = Integer.parseInt(durasi.getText());

                if (namaPenyewa.isEmpty() || tanggalSewa.isEmpty()
                        || pilihan == null || keterangan.isEmpty()
                        || lama <= 0) {
                    informasi.setText("Semua data harus diisi dengan benar!");
                    return;
                }

                Lapangan lapangan;

                if (pilihan.equals("Futsal")) {
                    lapangan = new Futsal(
                            namaPenyewa, tanggalSewa, lama, keterangan);
                } else {
                    lapangan = new Badminton(
                            namaPenyewa, tanggalSewa, lama, keterangan);
                }

                sistem.tambahLapangan(lapangan);

                hasil.appendText(
                        "Penyewa: " + namaPenyewa
                        + "\nTanggal: " + tanggalSewa
                        + "\nJenis: " + pilihan
                        + "\nDurasi: " + lama + " jam"
                        + "\nHarga: Rp"
                        + (pilihan.equals("Futsal")
                        ? lama * 100000 : lama * 50000)
                        + "\n-----------------------------\n"
                );

                informasi.setText("Penyewaan berhasil ditambahkan!");

                nama.clear();
                tanggal.clear();
                durasi.clear();
                detail.clear();
                jenis.setValue(null);

            } catch (NumberFormatException ex) {
                informasi.setText("Durasi harus berupa angka!");
            }
        });

        keluar.setOnAction(e -> tampilkanLogin());

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.add(new Label("Nama Penyewa"), 0, 0);
        form.add(nama, 1, 0);
        form.add(new Label("Tanggal"), 0, 1);
        form.add(tanggal, 1, 1);
        form.add(new Label("Durasi"), 0, 2);
        form.add(durasi, 1, 2);
        form.add(new Label("Jenis Lapangan"), 0, 3);
        form.add(jenis, 1, 3);
        form.add(new Label("Ukuran / Tipe"), 0, 4);
        form.add(detail, 1, 4);

       Button simpan = new Button("Simpan Data");
Button muat = new Button("Muat Data");

simpan.setOnAction(e -> {
    sistem.simpanData();
    informasi.setText("Data berhasil disimpan!");
});

muat.setOnAction(e -> {
    sistem.muatData();
    informasi.setText(
        "Data berhasil dimuat. Total lapangan: "
        + sistem.jumlahLapangan()
    );
    sistem.tampilkanLapangan();
});

HBox tombol = new HBox(10, tambah, simpan, muat, keluar);
tombol.setAlignment(Pos.CENTER_LEFT);

        VBox kiri = new VBox(12, judul, informasi, form, tombol);
        kiri.setPadding(new Insets(20));

        VBox kanan = new VBox(10,
                new Label("DAFTAR PENYEWAAN"), hasil);
        kanan.setPadding(new Insets(20));
        VBox.setVgrow(hasil, Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.setLeft(kiri);
        root.setCenter(kanan);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 950, 600);
        stage.setScene(scene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
