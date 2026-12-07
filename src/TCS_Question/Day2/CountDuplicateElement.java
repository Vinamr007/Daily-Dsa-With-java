package TCS_Question.Day2;

import java.util.HashSet;

public class CountDuplicateElement {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5};

        HashSet<Integer> set = new HashSet<>();

        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i])){
                count++;
            }else{
                set.add(arr[i]);
            }
        }

        System.out.println(count);

    }
}
