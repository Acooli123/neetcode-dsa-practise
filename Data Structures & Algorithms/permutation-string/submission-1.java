class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        char str1[] = s1.toCharArray();
        Arrays.sort(str1);

        for(int i=0; i<=n - m; i++){
            char window[] = s2.substring(i, i+m).toCharArray();
            Arrays.sort(window);

            if(Arrays.equals(str1, window)){
                return true;
            }
        }

        return false;
    }
}
