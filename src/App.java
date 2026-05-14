import java.util.Locale;
import java.util.Scanner;
import java.text.NumberFormat;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan golongan karyawan (A/B/C): ");
        String gol = sc.next().trim().toUpperCase();
        System.out.print("Masukkan jam lembur (angka, 0 jika tidak lembur): ");
        int jam = 0;
        try {
            jam = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Input jam lembur tidak valid.");
            sc.close();
            return;
        }

        if (jam < 0) {
            System.out.println("Jam lembur tidak boleh negatif.");
            sc.close();
            return;
        }

        double gajiPokok;
        if (gol.equals("A")) {
            gajiPokok = 5_000_000;
        } else if (gol.equals("B")) {
            gajiPokok = 6_500_000;
        } else if (gol.equals("C")) {
            gajiPokok = 9_500_000;
        } else {
            System.out.println("Golongan tidak dikenal. Gunakan A, B, atau C.");
            sc.close();
            return;
        }

        double persenPerJam;
        if (jam == 0) {
            persenPerJam = 0.0;
        } else if (jam == 1) {
            persenPerJam = 0.30;
        } else if (jam == 2) {
            persenPerJam = 0.32;
        } else if (jam == 3) {
            persenPerJam = 0.34;
        } else if (jam == 4) {
            persenPerJam = 0.36;
        } else { // jam >= 5
            persenPerJam = 0.38;
        }

        double gajiLembur = gajiPokok * persenPerJam * jam;
        double total = gajiPokok + gajiLembur;

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        System.out.println();
        System.out.println("Gaji pokok   : " + nf.format(gajiPokok));
        System.out.println("Gaji lembur  : " + nf.format(gajiLembur));
        System.out.println("------------------------------");
        System.out.println("Jumlah penghasilan: " + nf.format(total));

        sc.close();
    }
}
