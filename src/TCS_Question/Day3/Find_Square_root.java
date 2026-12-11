package TCS_Question.Day3;

public class Find_Square_root {
    public static void squareroot(int target){
        for(int i=1;i<=target;i++){
            if(i*i==target){
                System.out.println(i);
                break;

            }
        }
    }
    public static void main(String[] args) {
        int target=36;
squareroot(target);
    }
}
