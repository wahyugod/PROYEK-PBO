// Inheritance: Staff mewarisi kelas Pegawai
public class Staff extends Pegawai {
    private int jamLembur;

    public Staff(String id, String nama, int jamLembur) {
        super(id, nama);
        this.jamLembur = jamLembur;
    }

    // Polimorfisme: Override method dari kelas induk
    @Override
    public void tampilkanInfo() {
        System.out.println("[Staff]   ID: " + getId() + " | Nama: " + getNama() + " | Jam Lembur: " + jamLembur + " jam");
    }
}