package TCS_Question.Day1;

public class Trace_Of_Square_Matrix {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int sum = 0;

        // Write your logic here
for(int i=0;i<arr.length;i++){
    sum+=arr[i][i];
}


        // Print trace
        System.out.println(sum);

    }
}
