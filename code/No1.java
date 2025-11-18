package TugasPBO_6_Muhammad_Rifa;

import java.util.ArrayList;

public class No1 {
    public static void main(String[] args) {
//      Variasi 1
        int[] array = {1,2,3,4,5};
        
//      Variasi 2
        int array2[][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9},
        };
        
//      Variasi 3
        ArrayList<Integer> array3 = new ArrayList<Integer> ();
        
        array3.add(1);
        array3.add(2);
        array3.add(3);
        array3.add(4);
        array3.add(5);
        
        System.out.println("Variasi 1");
        for (int i = 0; i < 5; i++) {
            System.out.print(array[i] + " ");
        }
        
        System.out.println();
        
        System.out.println("Variasi 2");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(array2[i][j] + " ");
            }
            System.out.println();
        }
        
        
        System.out.println("Variasi 3");
        System.out.println(array3);
    }
}
