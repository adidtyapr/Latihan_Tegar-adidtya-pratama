import java.util.Scanner;

public class datanilaimahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] namamahasiswa = new String[3]
        int[] nilaimahasiswa = new int[3]

        boolean dataAda = false;
        boolean lanjut = true;

         do {
            System.out.println("\n=== MENU DATA NILAI MAHASISWA ===");
            System.out.println("1. Input Nilai Mahasiswa");
            System.out.println("2. Tampilkan Semua Nilai Mahasiswa");
            System.out.println("3. Hitung Jumlah Mahasiswa Lulus dan Tidak Lulus");
            System.out.println("4. Keluar Program");
            System.out.print("Pilih menu : ");

            int pilihan = input.nextInt();
            input.nextLine();

             if (menu == 1) {
                for (int index = 0; {
                    System.out.print("Masukkan nama mahasiswa ke-" + (i + 1) + ": ");
                    namamahasiswa[i] = input.nextLine();

                    System.out.print("Masukkan nilai akhir: ");
                    dataNilai[i] = input.nextInt();
                    input.nextLine();
                }
                dataAda = true;

            

                  } while (lanjut);

        input.close();
        System.out.println("Aplikasi ditutup.");
    }
}






