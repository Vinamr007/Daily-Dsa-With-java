package TCS_Question.Day2;

public class TargetOccurance {
    public static void main(String[] args) {
        int[] arr = {5, 8, 1, 6};
        int target = 3;

boolean fins=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println(i);
                fins=true;
                break;
            }
        }

if(!fins){
    System.out.println("-1");
}

    }
}
