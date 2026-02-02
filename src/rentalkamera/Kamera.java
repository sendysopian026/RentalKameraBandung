/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalkamera;

/*
 * Abstract Class Kamera
 * Superclass dari DSLR dan Mirrorless
 */
public abstract class Kamera implements OperasiData {

    // ✅ Minimal 3 atribut PRIVATE (sesuai ketentuan)
    private String id;
    private String merk;
    private double hargaSewa;
    private StatusKamera status;

    // ✅ Constructor berparameter
    public Kamera(String id, String merk, double hargaSewa) {
        this.id = id;
        this.merk = merk;
        this.hargaSewa = hargaSewa;
        this.status = StatusKamera.TERSEDIA;
    }

    // ✅ Abstract method
    public abstract double hitungBiaya(int hari);

    // ====== ENKAPSULASI (GETTER & SETTER) ======
    public String getId() {
        return id;
    }

    public String getMerk() {
        return merk;
    }

    public double getHargaSewa() {
        return hargaSewa;
    }

    public StatusKamera getStatus() {
        return status;
    }

    public void setStatus(StatusKamera status) {
        this.status = status;
    }

    // ✅ Method tambahan
    @Override
    public boolean cekStatus() {
        return status == StatusKamera.TERSEDIA;
    }
}

