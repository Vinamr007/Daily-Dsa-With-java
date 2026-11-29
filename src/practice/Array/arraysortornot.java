package practice.Array;

public class arraysortornot {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};


int count=0;
for(int i=0;i<arr.length-1;i++){
    if(arr[i]>arr[i+1]){
        count++;
        System.out.println("array is not sorted");
        return;
    }
}
if(count==0){
    System.out.println("array is sorted");
}


    }
}
