/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalkamera;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

/*
 * Main Class
 * Menu utama + File Handling + Hapus Data
 */
public class Main {

    static ArrayList<Kamera> daftarKamera = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    static final String FILE_NAME = "data_kamera.txt";

    public static void main(String[] args) {

        // Baca data dari file saat program dijalankan
        bacaFile();

        int pilih;
        do {
            System.out.println("\n=== RENTAL KAMERA BANDUNG ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Ubah Status");
            System.out.println("5. Cek Status");
            System.out.println("6. Hapus Data");
            System.out.println("7. Keluar");
            System.out.print("Pilih Menu: ");

            pilih = Integer.parseInt(input.nextLine());

            switch (pilih) {
                case 1 -> tambahData();
                case 2 -> tampilData();
                case 3 -> cariData();
                case 4 -> ubahStatus();
                case 5 -> cekStatus();
                case 6 -> hapusData();
                case 7 -> simpanFile();
            }

        } while (pilih != 7);
    }

    // ================= MENU =================

    static void tambahData() {
        System.out.print("ID Kamera: ");
        String id = input.nextLine();

        System.out.print("Merk Kamera: ");
        String merk = input.nextLine();

        System.out.print("Harga Sewa per Hari: ");
        double harga = Double.parseDouble(input.nextLine());

        System.out.print("Jenis Kamera (1 = DSLR, 2 = Mirrorless): ");
        int jenis = Integer.parseInt(input.nextLine());

        if (jenis == 1) {
            System.out.print("Resolusi (MP): ");
            int resolusi = Integer.parseInt(input.nextLine());

            System.out.print("Flash Built-in (true/false): ");
            boolean flash = Boolean.parseBoolean(input.nextLine());

            System.out.print("Tipe Sensor: ");
            String sensor = input.nextLine();

            daftarKamera.add(new DSLR(id, merk, harga, resolusi, flash, sensor));
        } else {
            System.out.print("Support Video 4K (true/false): ");
            boolean video4k = Boolean.parseBoolean(input.nextLine());

            System.out.print("Berat Kamera (gram): ");
            int berat = Integer.parseInt(input.nextLine());

            System.out.print("IBIS (true/false): ");
            boolean ibis = Boolean.parseBoolean(input.nextLine());

            daftarKamera.add(new Mirrorless(id, merk, harga, video4k, berat, ibis));
        }

        System.out.println("Data kamera berhasil ditambahkan.");
    }

    static void tampilData() {
        if (daftarKamera.isEmpty()) {
            System.out.println("Belum ada data kamera.");
            return;
        }

        for (Kamera k : daftarKamera) {
            k.tampilData(); // Polymorphism
        }
    }

    static void cariData() {
        System.out.print("Masukkan ID Kamera: ");
        String id = input.nextLine();

        for (Kamera k : daftarKamera) {
            if (k.getId().equalsIgnoreCase(id)) {
                k.tampilData();
                return;
            }
        }
        System.out.println("Data kamera tidak ditemukan.");
    }

    static void ubahStatus() {
        System.out.print("Masukkan ID Kamera: ");
        String id = input.nextLine();

        for (Kamera k : daftarKamera) {
            if (k.getId().equalsIgnoreCase(id)) {
                k.setStatus(StatusKamera.DISEWA);
                System.out.println("Status kamera berhasil diubah.");
                return;
            }
        }
        System.out.println("Kamera tidak ditemukan.");
    }

    static void cekStatus() {
        for (Kamera k : daftarKamera) {
            System.out.println(k.getId() + " : " + k.getStatus());
        }
    }

    /*
     * Hapus data kamera
     * Data dihapus dari ArrayList
     */
    static void hapusData() {
        System.out.print("Masukkan ID Kamera yang akan dihapus: ");
        String id = input.nextLine();

        for (int i = 0; i < daftarKamera.size(); i++) {
            if (daftarKamera.get(i).getId().equalsIgnoreCase(id)) {
                daftarKamera.remove(i);
                System.out.println("Data kamera berhasil dihapus.");
                return;
            }
        }
        System.out.println("Data kamera tidak ditemukan.");
    }

    // ================= FILE HANDLING =================

    static void simpanFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Kamera k : daftarKamera) {
                if (k instanceof DSLR d) {
                    bw.write("DSLR;" + d.getId() + ";" + d.getMerk() + ";" +
                             d.getHargaSewa() + ";" + d.getStatus());
                } else if (k instanceof Mirrorless m) {
                    bw.write("MIRRORLESS;" + m.getId() + ";" + m.getMerk() + ";" +
                             m.getHargaSewa() + ";" + m.getStatus());
                }
                bw.newLine();
            }
            System.out.println("Data berhasil disimpan ke file.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data.");
        }
    }

    static void bacaFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] data = baris.split(";");
                String jenis = data[0];
                String id = data[1];
                String merk = data[2];
                double harga = Double.parseDouble(data[3]);
                StatusKamera status = StatusKamera.valueOf(data[4]);

                Kamera kamera;
                if (jenis.equals("DSLR")) {
                    kamera = new DSLR(id, merk, harga, 24, true, "CMOS");
                } else {
                    kamera = new Mirrorless(id, merk, harga, true, 500, true);
                }

                kamera.setStatus(status);
                daftarKamera.add(kamera);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file.");
        }
    }
}
