
class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        
        Arrays.sort(strs);
        
        int n = strs.length;
        String first = strs[0];
        String last = strs[n - 1];
        int i = 0;
        
        while (i < first.length() && i < last.length()) {
            if (first.charAt(i) == last.charAt(i)) {
                i++;
            } else {
                break;
            }
        }
        
        return first.substring(0, i);
    }
}
