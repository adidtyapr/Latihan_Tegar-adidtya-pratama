import java.util.Scanner;

public class Tugas {

    public double hitungTP(double gajiPokok, double tunjangan) {
        return gajiPokok + tunjangan;
    }

    public String kategoriPendapatanKaryawan(double totalPendapatan) {
        if (totalPendapatan > 10000000) {
            return "Pendapatan Besar";
        } else {
            return "Pendapatan Kecil";
        }
    }
    public void Hasil(double totalPendapatan, String kategori) {
        System.out.println("Gaji bersih = " + totalPendapatan);
        System.out.println("Kategori Pendapatan       = " + kategori);
    }

    public static void main(String[] args) {
        Tugas apk = new Tugas();
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Gaji Pokok= ");
        double gajiPokok = input.nextDouble();

        System.out.print("Masukkan Tunjangan= ");
        double tunjangan = input.nextDouble();

        double totalPendapatan = apk.hitungTP(gajiPokok, tunjangan);
        String kategori = apk.kategoriPendapatanKaryawan(totalPendapatan);

        apk.Hasil(totalPendapatan, kategori);

        input.close();
    }
}