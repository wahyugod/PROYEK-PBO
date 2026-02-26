// Inheritance: Manager mewarisi kelas Pegawai
public class Manager extends Pegawai {
    private double tunjangan;

    public Manager(String id, String nama, double tunjangan) {
        super(id, nama); // Memanggil constructor kelas induk
        this.tunjangan = tunjangan;
    }

    // Polimorfisme: Override method dari kelas induk
    @Override
    public void tampilkanInfo() {
        System.out.println("[Manager] ID: " + getId() + " | Nama: " + getNama() + " | Tunjangan: Rp" + tunjangan);
    }
}