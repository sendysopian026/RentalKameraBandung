/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalkamera;

/*
 * Class Mirrorless
 * Subclass dari Kamera
 */
public class Mirrorless extends Kamera {

    // ✅ Minimal 3 atribut PRIVATE
    private boolean video4K;
    private int beratGram;
    private boolean ibis;

    // ✅ Constructor berparameter
    public Mirrorless(String id, String merk, double hargaSewa,
                      boolean video4K, int beratGram, boolean ibis) {
        super(id, merk, hargaSewa);
        this.video4K = video4K;
        this.beratGram = beratGram;
        this.ibis = ibis;
    }

    // ✅ Override abstract method
    @Override
    public double hitungBiaya(int hari) {
        return (getHargaSewa() * hari) + 50000;
    }

    // ✅ Method tambahan
    @Override
    public void tampilData() {
        System.out.println("Mirrorless | ID: " + getId() +
                " | Merk: " + getMerk() +
                " | 4K: " + video4K +
                " | IBIS: " + ibis +
                " | Berat: " + beratGram + "g" +
                " | Status: " + getStatus());
    }

    // ✅ Getter
    public boolean isVideo4K() {
        return video4K;
    }
}
