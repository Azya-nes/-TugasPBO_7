package tugastbo7;

    public class PersegiPanjang {

    static int keliling(int p, int l) {
        return 2 * (p + l);
    }

    public static void main(String[] args) {
        int panjang = 10;
        int lebar = 5;

        System.out.println("Keliling = " + keliling(panjang, lebar));
    }
}
