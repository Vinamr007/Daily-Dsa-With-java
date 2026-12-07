package TCS_Question;

public class LeftRotateanArraybyOnePosition {

    public static void reverse(int[] arr,int st , int end ){
         st=0;
         end=arr.length-1;

        while(st<end){
            int temp=arr[st];
             arr[st]=arr[end];
            arr[end]=temp;
            st++;
            end--;

        }


    }

  public static void reverse2(int[] arr,int st , int end){

  }



    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        // Write your logic here


        reverse(arr);


        // Print rotated array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
