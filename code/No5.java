package TugasPBO_6_Muhammad_Rifa;

import java.util.Scanner;

public class No5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        try {
            System.out.print("Masukan Baris : ");
            int b = s.nextInt();
            System.out.print("Masukan Kolom : ");
            int k = s.nextInt();
            
            int matriks[][] = new int[b][k];
            int hasil[][] = new int[b][k];
            
            for (int i = 0; i < b; i++) {
                for (int j = 0; j < k; j++) {
                    System.out.print("Masukan Nilai baris ke-"+(i+1)+" kolom ke-"+(j+1)+" : ");
                    matriks[i][j] = s.nextInt();
                }
                System.out.println();
            }
            
            for (int i = 0; i < b; i++) {
                for (int j = 0; j < k; j++) {
                    hasil[i][j] = matriks[i][j] + matriks[i][j];
                }
            }
            
            System.out.println("Hasil Penjumlahan Matriks");
            for (int i = 0; i < b; i++) {
                for (int j = 0; j < k; j++) {
                    System.out.print(hasil[i][j] + " "); 
                }
                System.out.println();
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
