package Array;

import java.util.HashMap;
import java.util.Map;

public class Major {
    public int majorityElement(int[] nums){
        Map<Integer, Integer> map = new HashMap<>();
        for(int num:nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        int result = 0;
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            if(entry.getValue()*2>nums.length){
                result= entry.getKey();
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Major major = new Major();
        System.out.println(major.majorityElement(new int[]{5,5,1,1,1,5,5}));
        
    }
}
