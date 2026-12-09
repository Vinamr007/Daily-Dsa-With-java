package TCS_Question.Day2;

public class unknowproblwm {
    public static  boolean isHarshad(int n) {
        // Your code goes here
        int sum=0;
        int n1=n;
        int rem=0;
        while(n>0){
            rem=n%10;
            sum+=rem;
            n/=10;
        }

        return n1%sum==0;

    }
    public static void main(String[] args) {
        int n=378;
        isHarshad(n);
    }
}
