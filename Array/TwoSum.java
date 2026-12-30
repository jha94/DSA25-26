package Array;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    int[] getIndices(int[] nums, int target){
        Map<Integer, Integer> map = new HashMap<>();
        for(int index=0;index<nums.length;index++){
            int diff = target-nums[index];
            if(map.containsKey(diff)){
                return new int[]{map.get(diff), index};
            }
            map.put(nums[index], index);
        }
        System.out.println(map);
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        TwoSum ts = new TwoSum();
        int[] result = ts.getIndices(new int[]{1,2,3, 4}, 5);
        for(int num:result){
            System.out.println(num);
        }
    }
}
