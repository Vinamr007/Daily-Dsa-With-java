package TCS_Question.Day1;

public class MoveZeroToend {
    public static void main(String[] args) {
        int[] arr = {0, -2, 0, 5, -7, 0, 3};
int[] a= new int[arr.length];
int index=0;

for(int i=0;i<arr.length;i++){
    if(arr[i]!=0){
        a[index]=arr[i];
        index++;
    }
}
for(int i=index+1;i<arr.length;i++){
    a[i]=0;

}

        for (int i = 0; i < arr.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
