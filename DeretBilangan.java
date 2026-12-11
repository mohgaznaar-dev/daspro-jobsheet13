import java.util.Scanner;
public class DeretBilangan {
    static int jumlahRekursif(int n) {
        int suku = 2 * n - 1;            
        if (n == 1) {                    
            System.out.print(suku);
            return suku;
        }

        int total = jumlahRekursif(n - 1);   
        System.out.print(" + " + suku);
        return total + suku;
    }
    static int jumlahIteratif(int n) {
        int total = 0;

        for (int i = 1; i <= n; i++) {
            int suku = 2 * i - 1;        
            if (i > 1) {
                System.out.print(" + ");
            }
            System.out.print(suku);
            total += suku;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("N harus lebih besar dari 0");
            return;
        }

        System.out.println("\nRekursif:");
        int hasilRekursif = jumlahRekursif(n);
        System.out.println(" = " + hasilRekursif);

        System.out.println("\nIteratif:");
        int hasilIteratif = jumlahIteratif(n);
        System.out.println(" = " + hasilIteratif);
        
        if (hasilRekursif == hasilIteratif) {
            System.out.println("\nHasil kedua fungsi SAMA");
        } else {
            System.out.println("\nHasil kedua fungsi BERBEDA");
        }
    }
}

