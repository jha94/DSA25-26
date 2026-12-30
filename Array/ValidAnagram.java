package Array;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {
    public boolean isAnagram(String s, String t){
        if(s.length()!=t.length()){
            return false;
        }
        Map<Character, Integer> map = new HashMap<>();
        for(Character charac:s.toCharArray()){
            map.put(charac, map.getOrDefault(charac, 0)+1);
        }
        for(Character charac:t.toCharArray()){
            if(!map.containsKey(charac)){
                return false;
            }
            map.put(charac, map.get(charac)-1);
            if(map.get(charac)==0){
                map.remove(charac);
            }
        }
        return map.size()==0;
    }
    public static void main(String[] args) {
        ValidAnagram va = new ValidAnagram();
        System.out.println(va.isAnagram("racecar", "carrace"));
    }
}
