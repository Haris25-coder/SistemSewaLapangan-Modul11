
package com.mycompany.sistemsewalapangan;

public class FasilitasUmum {

    private String fasilitasLapangan;
    private String fasilitasTambahan;

    public FasilitasUmum() {
        fasilitasLapangan = "Lampu dan tempat parkir";
        fasilitasTambahan = "Ruang tunggu dan toilet";
    }

    public void tampilkanFasilitas() {
        System.out.println("\n=== FASILITAS SISTEM ===");
        System.out.println("Fasilitas lapangan : " + fasilitasLapangan);
        System.out.println("Fasilitas tambahan : " + fasilitasTambahan);
    }
}
