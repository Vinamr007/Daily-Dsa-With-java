package TCS_Question.Day3;

import jdk.swing.interop.SwingInterOpUtils;

public class CountOccurrencesinaSortedArray {
    public static void answer(int[] arr,int target){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                count++;
            }
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
       int[] arr = {0, 0, 1, 1, 1, 2, 3};
       int target = 1;
       answer(arr,target);
    }
}
