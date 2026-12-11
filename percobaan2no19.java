import java.util.Scanner;
public class percobaan2no19 {
   static int hitungPangkat(int x, int y) {
    if (y == 0) {
        return (1);
    }else{
        return (x * hitungPangkat(x, y - 1));
    }
  }
  static int hitungPangkatDeret(int x, int y) {
        if (y == 0) {
            System.out.print("1=");
            return 1;
        } else {
            System.out.print(x + "x");
            return x * hitungPangkatDeret(x, y - 1);
        }
    }
    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil *= x;
        }
        return hasil;
    }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int bilangan, pangkat;

    System.out.print("bilangan yang di hitung: ");
    bilangan = sc.nextInt();
    System.out.print("pangkat:");
    pangkat = sc. nextInt();

    System.out.println("\n--- Hasil Perhitungan ---");
        System.out.println("1. Rekursif (standar) : " + hitungPangkat(bilangan, pangkat));

        System.out.print("2. Rekursif (deret)   : ");
        int hasilDeret = hitungPangkatDeret(bilangan, pangkat);
        System.out.println(hasilDeret);

        System.out.println("3. Iteratif : " + hitungPangkatIteratif(bilangan, pangkat));
  }
}
