package TCS_Question.Day3;

public class Replace_Element_by_their_Rank {

    public static void replacearray(int[] arr) {

        int index=0;
        int[] arr1=new int[arr.length];

for(int i=0;i<arr.length-1;i++){
    for(int j=i+1;j<arr.length;j++){
        if(arr[i]>arr[j]){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
    }
}




        //  int[] arr={20,15,26,2,98,6};
//        for(int i=0;i<arr.length-1;i++){
//            int min=arr[i];
//            for(int j=i+1;j<arr.length;j++){
//                if(arr[i]>arr[j]){
//                    min=arr[j];
//                }
//            }
//            int temp=arr[i];
//            arr[i]=arr[min];
//            arr[min]=temp;
//            arr1[index++]=min;
//        }
        for(int x:arr){
           System.out.print(x+" ");
       }
    }

    public static void main(String[] args) {

        int[] arr={20,15,26,2,98,6};



replacearray(arr);





    }
}
