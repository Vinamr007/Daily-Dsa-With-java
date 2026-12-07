package TCS_Question;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Unique_element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Take input
        int n = sc.nextInt();

        // 2. Create array
        int[] arr = new int[n];


        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int unique = 0;


        // 3. Write your logic here by @nd logic
        for(int i=0;i<n;i++){
            unique=unique^ arr[i];

        }

        // 3. Write your logic here
//        for (int i = 0; i < arr.length - 1; i++) {
//            int count = 0;
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[j] == arr[i]) {
//                    count++;
//                }
//            }
//            if (count == 0) {
//                unique = arr[i];
//                break;
//            }
//        }

        // 4. Print the answer
        System.out.println(unique);

    }
}