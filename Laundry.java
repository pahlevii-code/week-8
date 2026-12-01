import java.util.Scanner;
public class Laundry {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("     LAUNDRY BERSIH UISI         ");
        System.out.println("=================================");


        System.out.print("Nama Pelanggan : ");
        String nama = in.nextLine();

        double berat = 0;
        while (berat <= 0){
            System.out.print("Berat Cucian (kg) : ");
            berat = in.nextDouble();
            if (berat <= 0) {
            System.out.println("Berat cucian harus lebih dari 0 kg. Silahkan masukkan berat cucian yang valid.");
            }
        }
        
            System.out.print("Pilih Jenis Layanan : ");
            System.out.print("1. Reguler (selesai 3 hari)");
            System.out.print("2. Express (selesai 1 hari)");
            System.out.print("Pilih (1/2) : ");
            int pilihlayanan = in.nextInt();
            in.nextLine(); // Consume the newline character

           String layanan = "";
           int hargaCuci = 0;

           if (pilihlayanan == 1) {
                layanan = "Reguler (selesai 3 hari)";
                hargaCuci = 6000;
           } else if (pilihlayanan == 2){
                layanan = "Express (selesai 1 hari)";
                hargaCuci = 9000;
           }

           System.out.print("Tambah Setrika? (y/n) : ");
           String Setrika = in.nextLine(); 
           System.out.print("Tambah Pewangi? (y/n) : ");
           String Pewangi = in.nextLine(); 
           System.out.print("Tambah Antar-Jemput? (y/n) : ");
           String Antar = in.nextLine(); 
           System.out.print("Member? (y/n) : ");
           String Member = in.nextLine(); 

           int biayaCuci = (int) (berat * hargaCuci);
           int biayaSetrika = 0;
           int biayaPewangi = 0;
           int biayaAntar = 0;

           if (Setrika.equalsIgnoreCase("y")) {
                biayaSetrika = (int) (berat * 2000);
           }
           if (Pewangi.equalsIgnoreCase("y")) {
                 biayaPewangi = (int) (berat * 1000);
            }
            if (Antar.equalsIgnoreCase("y")) {
                 biayaAntar = 10000;
            }

              int subtotal = biayaCuci + biayaSetrika + biayaPewangi + biayaAntar;
              int diskon = 0;
              if (Member.equalsIgnoreCase("y")) {
                    diskon = (int) (subtotal * 0.05);
            }
            int totalbayar = subtotal - diskon;

        System.out.println("---------------------------------");
        System.out.println("          NOTA LAUNDY            ");
        System.out.println("---------------------------------");
        System.out.println("Nama Pelanggan : " + nama);
        System.out.println("Layanan        : " + layanan);
        System.out.println("Berat Cucian   : " + berat + " kg");  
        System.out.println("----------------------------------------");
        System.out.println("Cuci (" + berat + " kg x Rp" + hargaCuci + ") : Rp " + biayaCuci);
    if (biayaSetrika > 0) {
        System.out.println("Setrika (" + berat + " kg x Rp2000) : Rp " + biayaSetrika);
    }
    if (biayaPewangi > 0) {
        System.out.println("Pewangi (" + berat + " kg x Rp1000) : Rp " + biayaPewangi);
    }
    if (biayaAntar > 0) {
        System.out.println("Antar-Jemput : Rp " + biayaAntar);
    }
    System.out.println("----------------------------------------");
    System.out.println("Subtotal         : Rp " + subtotal);
    if (Member.equalsIgnoreCase("y")) {
        System.out.println("Diskon    Member (5%)    : Rp " + diskon);
    }
    System.out.println("Total Bayar      : Rp " + totalbayar);
    System.out.print("Uang Bayar      : Rp ");
    int uangBayar = in.nextInt();
    int kembalian = uangBayar - totalbayar;

    System.out.println("Kembalian         : Rp " + kembalian);
    System.out.println("----------------------------------------");
    System.out.println("Terima kasih, cucian Anda segera kami proses!");
}
}
           