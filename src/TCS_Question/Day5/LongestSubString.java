package TCS_Question.Day5;

import java.util.HashMap;
import java.util.HashSet;

public class LongestSubString {
    public static void main(String[] args) {
        String str="abcabcbb";

        HashSet<Character> set= new HashSet<>();

        int left=0;
        int maxlength=0;

        for(int right=0;right<str.length();right++){

            char ch= str.charAt(right);

            while(set.contains(ch)){
                set.remove(str.charAt(right));
                left++;

            }
            set.add(ch);

            maxlength=Math.max(maxlength,right-left+1);
        }
        System.out.println(maxlength);
    }
}
