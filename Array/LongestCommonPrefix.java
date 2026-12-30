package Array;

public class LongestCommonPrefix {
    public String getPrefix(String[] strs) {
        if (strs.length == 0) {
            return "";
        }
        if (strs.length == 1) {
            return strs[0];
        }
        String firstWord = strs[0];
        String result = "";
        for (int index = 0; index < firstWord.length(); index++) {
            char charac = firstWord.charAt(index);
            for (int ind = 1; ind < strs.length; ind++) {
                if (index >= strs[ind].length() || charac != strs[ind].charAt(index)) {
                    return result;
                }
            }
            result += charac;
        }
        return result;
    }

    public static void main(String[] args) {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        System.out.println(lcp.getPrefix(new String[] { "bat", "bag", "bank", "band" }));
    }
}
