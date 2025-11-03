import java.util.Scanner;

public class UKL3NilaiRataRata {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Masukkan jumlah nilai yang akan dihitung rata ratanya:");
        int jumlahNilai = input.nextInt();
        double total = 0;
        for (int i = 1; i <= jumlahNilai; i++){
            System.out.println("Masukkan nilai ke-" + i + ":");
            double nilai = input.nextDouble();
            total += nilai;
            if (i == jumlahNilai){
                double rataRata = total / jumlahNilai;
                System.out.println("Rata-rata dari " + jumlahNilai + " nilai adalah: " + rataRata);
            }
        }        
    }
}
