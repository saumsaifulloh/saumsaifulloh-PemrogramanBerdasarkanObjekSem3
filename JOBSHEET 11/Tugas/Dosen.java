public class Dosen extends Pegawai implements Comparable<Dosen> {
    public String nidn;

    public Dosen(String nip, String nama, String nidn) {
        super(nip, nama);
        this.nidn = nidn;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("NIDN: " + nidn);
    }

    // TUGAS: urutkan dosen berdasarkan NIDN, bukan nama.
    @Override
    public int compareTo(Dosen other) {
        return this.nidn.compareTo(other.nidn);
    }
}
