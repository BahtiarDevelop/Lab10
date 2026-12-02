import java.util.Scanner;

public class Lab10_Bahtiar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai (0-100): ");
        int nilai = input.nextInt();

        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid! Masukkan nilai antara 0 sampai 100.");
        } else if (nilai >= 86) {
            System.out.println("Kategori: A");
        } else if (nilai >= 81) {
            System.out.println("Kategori: A-");
        } else if (nilai >= 76) {
            System.out.println("Kategori: B+");
        } else if (nilai >= 71) {
            System.out.println("Kategori: B");
        } else if (nilai >= 66) {
            System.out.println("Kategori: B-");
        } else if (nilai >= 61) {
            System.out.println("Kategori: C+");
        } else if (nilai >= 56) {
            System.out.println("Kategori: C");
        } else {
            System.out.println("Kategori: D/E");
        }
    }
}
