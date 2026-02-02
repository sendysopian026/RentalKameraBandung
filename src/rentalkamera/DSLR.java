/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalkamera;

/*
 * Class DSLR
 * Subclass dari Kamera
 */
public class DSLR extends Kamera {

    // ✅ Minimal 3 atribut PRIVATE
    private int resolusi;
    private boolean flashBuiltIn;
    private String tipeSensor;

    // ✅ Constructor berparameter
    public DSLR(String id, String merk, double hargaSewa,
                int resolusi, boolean flashBuiltIn, String tipeSensor) {
        super(id, merk, hargaSewa);
        this.resolusi = resolusi;
        this.flashBuiltIn = flashBuiltIn;
        this.tipeSensor = tipeSensor;
    }

    // ✅ Override abstract method
    @Override
    public double hitungBiaya(int hari) {
        return getHargaSewa() * hari;
    }

    // ✅ Method tambahan
    @Override
    public void tampilData() {
        System.out.println("DSLR | ID: " + getId() +
                " | Merk: " + getMerk() +
                " | Resolusi: " + resolusi + "MP" +
                " | Sensor: " + tipeSensor +
                " | Flash: " + flashBuiltIn +
                " | Status: " + getStatus());
    }

    // ✅ Getter (enkapsulasi)
    public int getResolusi() {
        return resolusi;
    }
}
