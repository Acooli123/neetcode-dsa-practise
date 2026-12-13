class Solution {
    public boolean isPalindrome(String s) {
        String rev = "";
        String str = "";
        int n = s.length();

        for(int i=0; i<n; i++){
            char ch = Character.toLowerCase(s.charAt(i));

            if(Character.isLetterOrDigit(ch)){
                str += ch;
            }
        }

        for(int i=str.length()-1; i>=0; i--){
            rev += str.charAt(i);
        }
        
        if(str.equals(rev))  return true;

        return false;
    }
}
