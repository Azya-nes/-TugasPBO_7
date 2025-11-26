package tugastbo7;

public class TebakLahir {

    static int hitung(int bulan, int tanggal) {
        return bulan * 100 + tanggal;
    }

    public static void main(String[] args) {
        int bulan = 1;   // Januari
        int tanggal = 14;

        int hasil = hitung(bulan, tanggal);
        System.out.println("Hasil akhirnya = " + hasil);
    }
}
