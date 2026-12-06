class Solution {
    public String firstPalindrome(String[] words) {
        String ans="";
        for(int i=0;i<words.length;i++){
            String str=words[i];
            String res=new StringBuilder(str).reverse().toString();
            if(res.equals(str)){
             ans+=str;
             break;
            }
        }
        return ans;
    }
}