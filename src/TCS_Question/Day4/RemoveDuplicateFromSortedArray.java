package TCS_Question.Day4;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicateFromSortedArray {
    public static void removeduplucate(int[] arr) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(!set.contains(arr[i])){
                set.add(arr[i]);
            }

        }

    System.out.println(set);


    }
    public static void main(String[] args) {
        int[] arr={0, 0, 3, 3, 5, 6};
        removeduplucate(arr);
    }
}
