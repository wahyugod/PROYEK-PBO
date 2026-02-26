public class Pegawai {
    // Enkapsulasi: Menyembunyikan data dengan access modifier private
    private String id;
    private String nama;

    // Constructor
    public Pegawai(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    // Getter dan Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    // Method yang akan di-override (Polimorfisme)
    public void tampilkanInfo() {
        System.out.println("ID: " + id + " | Nama: " + nama);
    }
}