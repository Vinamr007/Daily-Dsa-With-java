package LeetCode;

import java.util.HashSet;

public class RemoveDuplicatFromsortedArray {
    public static void main(String[] args) {
        int[] a={1,1,2};

        HashSet<Integer> set= new HashSet<>();

        for(int x: a){
            set.add(x);
        }

        System.out.println(set.size());
    }
}
