package tugastbo7;

class Civitas {
    String nama;
    String status;

    Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void info() {
        System.out.println(nama + " adalah bagian dari civitas akademika Fakultas Teknik sebagai " + status);
    }
}

class Dosen extends Civitas {
    Dosen(String nama) {
        super(nama, "Dosen");
    }
}

class Mahasiswa extends Civitas {
    Mahasiswa(String nama) {
        super(nama, "Mahasiswa");
    }
}

class Staff extends Civitas {
    Staff(String nama) {
        super(nama, "Staff");
    }
}

public class Civil {
    public static void main(String[] args) {
        Dosen d = new Dosen("Pak Budi");
        Mahasiswa m = new Mahasiswa("Agus");
        Staff s = new Staff("Siti");

        d.info();
        m.info();
        s.info();
    }
}