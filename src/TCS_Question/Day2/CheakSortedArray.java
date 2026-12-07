package TCS_Question.Day2;

public class CheakSortedArray {
    public static void main(String[] args) {
        int[] arr={1, 3, 2, 4, 5};

        boolean issorted=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                issorted=false;
            }
        }
        if(issorted){
            System.out.println("Array is sorted");
        }else{
            System.out.println("Array is not sorted");
        }
    }
}
