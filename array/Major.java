package array;

import java.util.HashMap;
import java.util.Map;

public class Major {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() * 2 > nums.length) {
                return entry.getKey();
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Major major = new Major();
        System.out.println(major.majorityElement(new int[]{3, 3, 4}));
    }
}
