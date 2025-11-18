package TugasPBO_6_Muhammad_Rifa;

import java.util.Scanner;

public class No4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int no = 1;
        
        try {
            System.out.print("Masukan Jumlah Mahasiswa : ");
            int n = s.nextInt();
            s.nextLine();
            
            String nama[] = new String[n];
            int nilai[] = new int[n];
            String status[] = new String[n];
            
            for (int i = 0; i < n; i++) {
//              Input Nama
                System.out.print("Masukan Nama : ");
                nama[i] = s.nextLine();
                
                
//              Input Nilai
                System.out.print("Masukan Nilai : ");
                nilai[i] = s.nextInt();
                s.nextLine();
                
//              Pengecekan Nilai dan Masukan Status
                if(nilai[i] >= 50 && nilai[i] <= 100 ){
                    status[i] = "Lulus";
                } else {
                    status[i] = "Tidak Lulus";
                }
                
            }
            System.out.println("Daftar Nilai Mahasiswa");
            System.out.println("------------------------------------");
            System.out.println("No\t Nama\t Nilai\t Status");
            System.out.println("------------------------------------");
            for (int i = 0; i < n; i++) {
                System.out.println(no++ + "\t" + nama[i] + "\t" + nilai[i] + "\t" + status[i]);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
