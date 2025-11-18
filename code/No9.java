package TugasPBO_6_Muhammad_Rifa;

public class No9 {
    public static void main(String[] args) {
        int age[] = {12, 4, 5, 2, 6};
        
        System.out.print("Cara 1 : ");
        for (int i = 0; i < 5; i++) {
            System.out.print(age[i] + " ");
        }
        
        System.out.println();
        
        System.out.print("Cara 2 : ");
        for(int idx : age) {
            System.out.print(idx + " ");
        }
    }
}
