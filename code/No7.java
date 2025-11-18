package TugasPBO_6_Muhammad_Rifa;

public class No7 extends Thread {
    @Override
    public void run() {
        try {
            System.out.println("Thread Baru: " + Thread.currentThread().getName() + " sedang berjalan.");

            for (int i = 0; i < 5; i++) {
                System.out.println("Thread Baru: Penghitung ke-" + (i + 1));
                Thread.sleep(500); 
            }
            
            System.out.println("Thread Baru: " + Thread.currentThread().getName() + " selesai dieksekusi.");
            
        } catch (InterruptedException e) {
            System.out.println("Thread " + Thread.currentThread().getName() + " diinterupsi.");
        }
    }
    public static void main(String[] args) {
        System.out.println("Thread Utama: Program dimulai.");

        No7 tr = new No7();

        tr.setName("WorkerThread-1");
        
        System.out.println("Thread Utama: Objek thread telah dibuat.");

        tr.start();

        System.out.println("Thread Utama: Melanjutkan tugas lain...");
        for (int i = 0; i < 3; i++) {
            System.out.println("Thread Utama: Tugas ke-" + (i + 1));
        }
        
        System.out.println("Thread Utama: Program selesai.");
    }
}
