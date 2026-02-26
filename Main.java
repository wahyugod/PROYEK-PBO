import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Polimorfisme: List bertipe Parent, tapi bisa diisi objek Child (Manager/Staff)
        ArrayList<Pegawai> daftarPegawai = new ArrayList<>(); 
        boolean jalan = true;

        // PERULANGAN: Menggunakan while untuk menu
        while (jalan) {
            System.out.println("\n=== Sistem Manajemen Pegawai ===");
            System.out.println("1. Tambah Manager");
            System.out.println("2. Tambah Staff");
            System.out.println("3. Tampilkan Data Pegawai");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            int pilihan = input.nextInt();
            input.nextLine();

            // PERCABANGAN 1: Menggunakan Switch-Case untuk menu
            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan ID Manager: ");
                    String idManager = input.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String namaManager = input.nextLine();
                    System.out.print("Masukkan Jumlah Tunjangan: ");
                    double tunjangan = input.nextDouble();
                    
                    daftarPegawai.add(new Manager(idManager, namaManager, tunjangan));
                    System.out.println("Berhasil menambahkan Manager!");
                    break;

                case 2:
                    System.out.print("Masukkan ID Staff: ");
                    String idStaff = input.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String namaStaff = input.nextLine();
                    System.out.print("Masukkan Jam Lembur: ");
                    int lembur = input.nextInt();
                    
                    // PERCABANGAN 2: Menggunakan IF untuk validasi
                    if (lembur < 0) {
                        System.out.println("Peringatan: Jam lembur tidak boleh minus! Sistem mengubahnya menjadi 0.");
                        lembur = 0;
                    }
                    
                    daftarPegawai.add(new Staff(idStaff, namaStaff, lembur));
                    System.out.println("Berhasil menambahkan Staff!");
                    break;

                case 3:
                    // PERCABANGAN 3: Menggunakan IF-ELSE
                    if (daftarPegawai.isEmpty()) {
                        System.out.println("Belum ada data pegawai yang terdaftar.");
                    } else {
                        System.out.println("\n--- Daftar Pegawai ---");
                        // PERULANGAN 2: Menggunakan for-each
                        for (Pegawai p : daftarPegawai) {
                            // Method ini otomatis menyesuaikan (polimorfisme) apakah ia memanggil method Manager atau Staff
                            p.tampilkanInfo(); 
                        }
                    }
                    break;

                case 4:
                    jalan = false;
                    System.out.println("Keluar dari program. Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
                    break;
            }
        }
        input.close();
    }
}