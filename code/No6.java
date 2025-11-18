package TugasPBO_6_Muhammad_Rifa;

import java.util.Scanner;

public class No6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int total = 0, avrg, count = 0;
        
        try {
            System.out.print("Masukan jumlah bilangan : ");
            int n = s.nextInt();
            int bil[] = new int[n];
            
            for (int i = 0; i < n; i++) {
                System.out.print("Masukan bilangan ke-" + (i+1) + " : ");
                bil[i] = s.nextInt();
                total += bil[i];
                count++;
            }
            
            avrg = total / count;
            
            System.out.println("Rata-rata Bilangan : " + avrg);
            
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
