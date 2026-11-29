package practice.Array;

import java.util.HashSet;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] arr={1, 2, 2, 3, 4, 4, 5};

        HashSet<Integer> Set=new HashSet<>();
        for(int x:arr){
            Set.add(x);
        }

        for(int x:Set){
            System.out.print(x+" ");
        }
    }
}
