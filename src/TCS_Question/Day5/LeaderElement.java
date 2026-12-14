package TCS_Question.Day5;

import java.util.ArrayList;
import java.util.List;

public class LeaderElement {
    public static void Solution(int[] nums){
int n=nums.length;
List<Integer> list=new ArrayList<Integer>();

for(int i=0;i<n;i++){
    boolean isLeader=true;

    for(int j=i+1;j<n;j++){
        if(nums[j]>nums[i]){
            isLeader=false;
        }
    }
    if(isLeader){
        list.add(nums[i]);
    }

}

        System.out.println(list);



    }
    public static void main(String[] args) {
        int[] nums = {10, 22, 12, 3, 0, 6};
        Solution(nums);
    }
}
