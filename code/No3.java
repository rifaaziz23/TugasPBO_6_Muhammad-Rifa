import java.util.Scanner;
import java.util.Arrays;

public class No3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = s.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            System.out.print("Masukkan elemen ke-" + (i + 1) + ": ");
            arr[i] = s.nextInt();
        }

        int max = arr[0], min = arr[0], idxMax = 0, idxMin = 0;
        for(int i = 0; i < n; i++){
            if(arr[i] > max){
                max = arr[i];
                idxMax = i;
            }
            if(arr[i] < min){
                min = arr[i];
                idxMin = i;
            }
        }

        System.out.println("Nilai terbesar: " + max + " berada di indeks " + idxMax);
        System.out.println("Nilai terkecil: " + min + " berada di indeks " + idxMin);

        int total = 0;
        for(int a : arr) total += a;
        double rata = (double) total / n;
        System.out.println("Total data: " + total);
        System.out.println("Rata-rata: " + rata);

        int totalGanjil = 0, totalGenap = 0;
        for(int i = 0; i < n; i++){
            if(i % 2 == 1) totalGanjil += arr[i];
            else totalGenap += arr[i];
        }

        System.out.println("Jumlah elemen indeks ganjil: " + totalGanjil);
        System.out.println("Jumlah elemen indeks genap: " + totalGenap);

        if(totalGanjil % 2 == 0) System.out.println("Total indeks ganjil bernilai Genap");
        else System.out.println("Total indeks ganjil bernilai Ganjil");

        Arrays.sort(arr);
        System.out.println("Urutan elemen array: " + Arrays.toString(arr));
    }
}
