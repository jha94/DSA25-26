package Array;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    int[] getIndices(int[] nums, int target){
        Map<Integer, Integer> indexMap = new HashMap<>();
        for(int index=0;index<nums.length;index++){
            int diff = target-nums[index];
            if(indexMap.containsKey(diff)){
                return new int[]{indexMap.get(diff) ,index};
            }
            indexMap.put(nums[index], index);
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        TwoSum ts = new TwoSum();
        int[] result = ts.getIndices(new int[]{1,2,3}, 7);
        for(int num:result){
            System.out.println(num);
        }
    }
}
