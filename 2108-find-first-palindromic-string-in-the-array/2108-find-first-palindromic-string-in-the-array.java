class Solution {
    public String firstPalindrome(String[] words) {
        String ans="";
        for(int i=0;i<words.length;i++){
            String str=words[i];
            int left=0;
            int right=str.length()-1;
            boolean ispalindrome=true;
            while(left<right){
                if(str.charAt(left)!=str.charAt(right)){
                    ispalindrome=false;
                    break;
                }
                left++;
                right--;
            }
            if(ispalindrome){
                ans+=str;
                break;
            }
        }
        return ans;
    }
}