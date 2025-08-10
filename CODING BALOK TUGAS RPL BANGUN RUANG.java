import java.until.Scanner ;

public class BangunRuang {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        int pilihan;

        System.out.println("Pilih bangun ruang:");
        System.out.println("1. Balok");
        System.out.print("Masukkan pilihan (1): ");
        pilihan = input.nextInt();

        switch (pilihan ) {
            case 1:
                System.out.print("Masukkan panjang: ");
                double panjang = input.nextDouble();
                System.out.print("Masukkan lebar: ");
                double lebar = input.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double tinggi = input.nextDouble();
                double volumeBalok = panjang * lebar * tinggi;
                double luasPermukaanBalok = 2 * (panjang * lebar * panjang * tinggi + lebar * tinggi);

                System.out.println("Volume balok: " + volumeBalok);
                System.out.println("Luas permukaan balok: " + luasPermukaanBalok);
                break;

            default:
                System.out.println("Pilihan tidak valid!");
        }

        input.close();
    }
}

