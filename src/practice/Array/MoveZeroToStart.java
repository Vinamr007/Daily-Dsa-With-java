package practice.Array;

import java.util.Arrays;

public class MoveZeroToStart {
    public static void main(String[] args) {
        int[] arr = {1, 0, 3, 0, 5, 0, 8};

        int index = arr.length - 1;

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index--;
            }
        }

        while (index >= 0) {
            arr[index] = 0;
            index--;
        }

        System.out.println(Arrays.toString(arr));



    }
}
