package TCS_Question.Day1;

public class MissinNumber {
    public static void main(String[] args) {
        int n = 5;

        int[] arr = {1, 2, 4, 5};

        // Write your logic here

int expectedsum=0;
for(int i=0;i<arr.length;i++){
    expectedsum+=arr[i];
}
int sum=0;

 sum=n*(n+1)/2;
int missingNumber=0;
missingNumber=sum-expectedsum;
        // Print missing number
        System.out.println(missingNumber);
    }
}
