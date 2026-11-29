package LeetCode;

public class Remove_element {
    public static int removeElement(int[] a,int target){


        int index=0;

        for(int i=0;i<a.length;i++){
            if(a[i]!=target) {
                a[index] = a[i];
                index++;
            }
        }
        return index;
    }
    public static void main(String[] args) {
        int[] a={3,2,2,3};

        int target=3;
        removeElement(a,target);
    }
}
