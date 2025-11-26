package tugastbo7;

import java.util.Scanner;

class MahaS {
    String nama;
    String npm;
    String kelas;

    MahaS(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampil() {
        System.out.println("\nDATA MAHASISWA");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class Soal7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan Nama : ");
        String n = in.nextLine();
        System.out.print("Masukkan NPM  : ");
        String p = in.nextLine();
        System.out.print("Masukkan Kelas: ");
        String k = in.nextLine();

        MahaS m = new MahaS(n, p, k);
        m.tampil();
    }
}
