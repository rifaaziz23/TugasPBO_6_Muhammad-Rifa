package TugasPBO_6_Muhammad_Rifa;
import java.util.Scanner;

public class No8 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Masukan jumlah thread: ");
        int n = s.nextInt();

        for (int i = 1; i <= n; i++) {
            int id = i;
            new Thread(() -> System.out.println("Thread ke-" + id + " berjalan")).start();
        }

        System.out.println("Thread utama berjalan");
    }
}
