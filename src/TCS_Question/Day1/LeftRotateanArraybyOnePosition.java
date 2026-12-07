package TCS_Question.Day1;

public class LeftRotateanArraybyOnePosition {

       public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        // Write your logic here

int first =arr[0];

for(int i=0;i<arr.length-1;i++){
    arr[i]=arr[i+1];
}
arr[arr.length-1]=first;

        // Print rotated array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
