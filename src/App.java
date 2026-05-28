import java.util.Locale;
import java.util.Scanner;
import java.text.NumberFormat;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan golongan karyawan (A/B/C): ");
        String gol = sc.next().trim().toUpperCase();
        System.out.print("Masukkan jam lembur (angka, 0 jika tidak lembur): ");
        int jam;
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

        // Array gaji untuk golongan A, B, C (index 0,1,2)
        double[] gaji = {5_000_000, 6_500_000, 9_500_000};
        // Array persen lembur per jam untuk 1..>=5 jam (index 0..4)
        double[] persen = {0.30, 0.32, 0.34, 0.36, 0.38};

        int idx = 0;
        if (gol.equals("A")) idx = 0;
        else if (gol.equals("B")) idx = 1;
        else if (gol.equals("C")) idx = 2;
        else {
            System.out.println("Golongan tidak dikenal. Gunakan A, B, atau C.");
            sc.close();
            return;
        }

        double gajiPokok = gaji[idx];

        double persenPerJam;
        if (jam == 0) persenPerJam = 0.0;
        else if (jam == 1) persenPerJam = persen[0];
        else if (jam == 2) persenPerJam = persen[1];
        else if (jam == 3) persenPerJam = persen[2];
        else if (jam == 4) persenPerJam = persen[3];
        else persenPerJam = persen[4]; // jam >= 5

        double gajiLembur = gajiPokok * persenPerJam * jam;
        double total = gajiPokok + gajiLembur;

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        System.out.println();
        System.out.println("Golongan      : " + gol);
        System.out.println("Gaji pokok    : " + nf.format(gajiPokok));
        System.out.println("Jam lembur    : " + jam + " jam");
        System.out.println("Persen/jam    : " + (int)(persenPerJam * 100) + "%");
        System.out.println("Gaji lembur   : " + nf.format(gajiLembur));
        System.out.println("------------------------------");
        System.out.println("Jumlah total  : " + nf.format(total));

        sc.close();
    }
}
