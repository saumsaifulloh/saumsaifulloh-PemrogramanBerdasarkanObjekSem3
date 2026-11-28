import java.util.ArrayList;

public class Demo {
    public static void main(String[] args) {
        Dosen dosen1 = new Dosen("19940201", "Widia, S.Kom. M.Kom", "199402");
        Dosen dosen2 = new Dosen("19701005", "Muhammad, S.T., M.T.", "197001");
        TenagaKependidikan tendik1 = new TenagaKependidikan("19750301", "Aida, A.Md.", "Tenaga Administrasi");
        TenagaKependidikan tendik2 = new TenagaKependidikan("19650304", "Rika, S.T.", "Tenaga Laboratorium");

        // Heterogeneous collection: berbagai subclass dimasukkan ke ArrayList Pegawai.
        ArrayList<Pegawai> daftarPegawai = new ArrayList<>();
        daftarPegawai.add(dosen1);
        daftarPegawai.add(dosen2);
        daftarPegawai.add(tendik1);
        daftarPegawai.add(tendik2);
        System.out.println("Jumlah Pegawai: " + daftarPegawai.size());

        System.out.println("\n=== Polymorphic displayInfo ===");
        for (Pegawai pegawai : daftarPegawai) {
            pegawai.displayInfo(); // method subclass dipanggil (overriding)
            System.out.println();
        }

        // Upcasting
        Pegawai pegawai1 = dosen1;
        System.out.println("=== Upcasting ===");
        pegawai1.displayInfo();

        // Downcasting aman setelah memastikan instance-nya Dosen
        if (pegawai1 instanceof Dosen) {
            Dosen newDosen = (Dosen) pegawai1;
            System.out.println("Nama: " + newDosen.nama);
            System.out.println("NIDN: " + newDosen.nidn);
            newDosen.mengajar();
        }

        System.out.println("\n=== Polymorphic argument ===");
        train(dosen1);
        train(tendik1);
    }

    public static void train(Pegawai pegawai) {
        System.out.println("\nMemberikan pelatihan untuk pegawai");
        pegawai.displayInfo();
        System.out.println("Mengenalkan lingkungan kampus");
        System.out.println("Menginfokan SOP/Juknis");
        if (pegawai instanceof Dosen) {
            System.out.println("Memberikan pelatihan pedagogik");
        }
    }
}
