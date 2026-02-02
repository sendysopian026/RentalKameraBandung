/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalkamera;

public class Sewa {

    private Kamera kamera;
    private int lamaHari;

    public Sewa(Kamera kamera, int lamaHari) {
        this.kamera = kamera;
        this.lamaHari = lamaHari;
        kamera.setStatus(StatusKamera.DISEWA);
    }

    public double totalBiaya() {
        return kamera.hitungBiaya(lamaHari);
    }
}

