package demoexamples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TripletSum {

    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4,2};
        Arrays.sort(nums);
        List<List<Integer>> result=new ArrayList<>();

        for (int i=0; i< nums.length-2;i++){
            if (i==0 || nums[i]!=nums[i-1]) {
                int left = i + 1, right = nums.length - 1,sum=0-nums[i];
                while (left<right){
                    if (nums[left]+nums[right]==sum){
                        result.add(List.of(nums[i],nums[left],nums[right]));
                        while (left<right && nums[left]==nums[left+1]) left++;
                        while (left<right && nums[right]==nums[right-1]) right--;
                        left++; right--;
                    } else if (nums[left]+nums[right]<sum) left++;
                    else right--;
                }
            }
        }
        System.out.println(result);
    }
}
