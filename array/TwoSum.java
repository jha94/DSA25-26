package array;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] getResults(int[] nums, int target){
        if(nums.length==0){
            return new int[]{-1, -1};
        }
        Map<Integer, Integer> map = new HashMap<>();
        for(int index=0;index<nums.length;index++){
            int diff = target-nums[index];
            if(map.containsKey(diff)){
                return new int[]{map.get(diff), index};
            }
            map.put(nums[index], index);
        }
        return new int[]{-1, -1};
    }
    public static void main(String[] args) {
        TwoSum twoSum = new TwoSum();
        int[] result = twoSum.getResults(new int[]{3,4,5,7}, 12);
        for(int num:result){
            System.out.println(num);
        }
    }
}
