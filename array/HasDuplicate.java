package array;

import java.util.HashSet;
import java.util.Set;
public class HasDuplicate {
    public boolean hasDuplicate(int[] nums){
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
        HasDuplicate hasDuplicate = new HasDuplicate();
        System.out.println(hasDuplicate.hasDuplicate(new int[]{1, 2, 3}));
    }
}
