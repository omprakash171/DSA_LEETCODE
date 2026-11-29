class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        int k = 0;
        if(n == 0){
            return "";
        }
        if(n == 1){
            return strs[0];
        }
        while(true){
            for(int i = 1; i < n; i++){
                if(k == strs[i].length() || k == strs[0].length()){
                    return strs[0].substring(0, k);
                }
                if(strs[i].charAt(k) != strs[0].charAt(k)){
                    return strs[0].substring(0, k);
                }
            }
            k++;
        }
        
    }
}