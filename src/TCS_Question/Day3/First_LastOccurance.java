package TCS_Question.Day3;

public class First_LastOccurance {
    public static void first_Last(int[] arr,int target){
int first=-1;
int last=-1;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {

                if (first == -1) {
                    first = i;
                }

                last = i;
            }
        } System.out.println("First Occurrence: " + first);
        System.out.println("Last Occurrence: " + last);

    }
    public static void main(String[] args) {
        int[] arr={5};
        int target=5;
first_Last(arr,target);
    }
}
