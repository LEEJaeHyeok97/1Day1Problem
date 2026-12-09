class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        int len = Integer.MAX_VALUE;
        for(String str: strs) {
            if(len > str.length()) len = Math.min(len, str.length());
        }
        String ans = "";
        for(int i = 0; i < len; i++) {
            String lcp = strs[0].substring(0, i+1);
            boolean flag = false;
            for(String str : strs) {
                if(!lcp.equals(str.substring(0, i + 1))) {
                    flag = true;
                }
            }

            if(!flag) ans = lcp;
            else break;
        }

        return ans;
    }
}