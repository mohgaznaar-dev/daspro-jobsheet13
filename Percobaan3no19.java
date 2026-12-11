import java.util.Scanner;
public class Percobaan3no19 {

    static double hitungLaba(double saldo, int tahun,double persenLaba) {
        if (tahun == 0) {
            return (saldo);
        } else {
            double faktorPertumbuhan = 1.0 + (persenLaba / 100.0);
            return faktorPertumbuhan * hitungLaba(saldo, tahun - 1, persenLaba);
        }
    }
    static double hitungLaba(double saldo, int tahun) {
        return hitungLaba(saldo, tahun, 11.0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Jumlah saldo awal : ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        tahun = sc.nextInt();
        System.out.print("presentase laba pertahun (%) [enter untuk default 11%]:");
        sc.nextLine();
        String inputPersen = sc.nextLine().trim();

        double saldoAkhir;
        if (inputPersen.isEmpty()) {
            saldoAkhir = hitungLaba(saldoAwal, tahun);
            System.out.println("Menggunakan laba default 11% per tahun.");
        } else {
            double persenLaba = Double.parseDouble(inputPersen);
            saldoAkhir = hitungLaba(saldoAwal, tahun, persenLaba);
            System.out.println("Menggunakan laba " + persenLaba + "% per tahun.");
        }
        System.out.print("Jumlah saldo setelah " + tahun + " tahun: " + saldoAkhir);
        sc.close();
    }
} 