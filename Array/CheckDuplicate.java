package Array;

import java.util.HashSet;
import java.util.Set;

public class CheckDuplicate {
    boolean hasDuplcaite(int[] nums){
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
        int[] nums = {1,2,3, 3};
        CheckDuplicate check = new CheckDuplicate();
        System.out.println(check.hasDuplcaite(nums));
    }
}
