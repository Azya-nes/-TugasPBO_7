package tugastbo7;

public class Rekursif {

    static void cetak(int n) {
        if (n == 0) return;
        System.out.println("Pemanggilan ke-" + n);
        cetak(n - 1);
    }

    public static void main(String[] args) {
        cetak(5);
    }
}
