package array;

import java.util.HashMap;
import java.util.Map;

public class Anagram {
    public boolean isAnagram(String s, String t){
        if(s.length()!=t.length()){
            return false;
        }
        Map<Character, Integer> map = new HashMap<>();
        for(char value:s.toCharArray()){
            map.put(value, map.getOrDefault(value, 0)+1);
        }
        for(char value2:t.toCharArray()){
            map.put(value2, map.getOrDefault(value2, 0)-1);
            if(map.get(value2)==0){
                map.remove(value2);
            }
        }
        return map.size()==0;
    }
    public static void main(String[] args) {
        Anagram checkAnagram = new Anagram();
        System.out.println(checkAnagram.isAnagram("carace", "racecar"));
    }
}
