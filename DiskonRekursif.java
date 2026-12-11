import java.util.Locale;
import java.util.Scanner;
public class DiskonRekursif {
    static final Locale ID = Locale.forLanguageTag("id-ID");
    
    static double hitungDiskon(double harga, int tahap, int jumlahTahap) {
        
        if (tahap > jumlahTahap) {
            return harga;
        }

        double hargaBaru = harga * 0.9;
        System.out.printf(ID, "Harga setelah diskon tahap %d: Rp%.2f%n", tahap, hargaBaru);

        return hitungDiskon(hargaBaru, tahap + 1, jumlahTahap);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan harga awal: ");
        double hargaAwal = input.nextDouble();

        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = input.nextInt();
        System.out.println();

        double hargaAkhir = hitungDiskon(hargaAwal, 1, jumlahTahap);

        System.out.printf(ID, "%nHarga akhir: Rp%.2f%n", hargaAkhir);
        input.close();
    }
}

