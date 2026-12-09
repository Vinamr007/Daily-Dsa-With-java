package TCS_Question.Day2;

import java.sql.SQLOutput;

public class Palindrome {
public static boolean isPalindrome(int x){
    int n1=x;

    int rem=0,rev=0;
    while (x > 0) {

        rem=x%10;
        rev=rev*10+rem;
        x=x/10;
    }

    if(x==rem){
        System.out.println("is palindrome");
        return true;
    }
    else{
        System.out.println("not palindrome");
        return false;
    }
}

    public static void main(String[] args) {
        int n=182;
        isPalindrome(n);
    }
}
