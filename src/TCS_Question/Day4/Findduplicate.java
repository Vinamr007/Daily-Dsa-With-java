package TCS_Question.Day4;

import java.util.HashSet;

public class Findduplicate {
    public static void finddup(int[] arr){
        HashSet<Integer> set =new HashSet<>();

        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i])){
                System.out.println("Duplicate Element"+arr[i]);
                break;
            }
            set.add(arr[i]);
        }
    }
    public static void main(String[] args) {
        int[] arr={1,3,4,2,2};
        finddup(arr);
    }
}
