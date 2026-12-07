package TCS_Question.Day1;

import java.util.HashSet;

public class FindDuplicate {
    public static void main(String[] args) {
        int[] arr = {1};
HashSet<Integer> set= new HashSet<>();


        // Write your logic here

    for(int i=0;i<arr.length-1;i++){
        int count=0;
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]==arr[j]){
                count++;
                break;
            }
        }

        if(count>0){
            set.add(arr[i]);
        }
    }

        // Print duplicate elements
        if(set.isEmpty()){
            System.out.println("No Duplicates");
        }else{
            System.out.println(set);

        }
    }
}
