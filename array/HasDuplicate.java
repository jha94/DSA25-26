package array;

import java.util.HashSet;
import java.util.Set;

public class HasDuplicate {
    public boolean isDuplicate(int[] nums){
        if(nums.length<2) return false;
        Set<Integer> unique = new HashSet<>();
        for(int num:nums){
            if(unique.contains(num)){
                return true;
            }
            unique.add(num);
        }
        return false;
    }
    public static void main(String[] args) {
        HasDuplicate hd = new HasDuplicate();
        System.out.println(hd.isDuplicate(new int[]{1,2,3,3}));
    }
}
