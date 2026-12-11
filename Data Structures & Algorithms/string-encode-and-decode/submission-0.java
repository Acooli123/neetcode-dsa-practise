class Solution {

    public String encode(List<String> strs) {
        int n = strs.size();
        String res = "";

        for(int i=0; i<n; i++){
            res += strs.get(i).length() + "#" + strs.get(i);
        }

        return res;
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        int i=0;
        int n = str.length();

        while(i < n){
            int j = i;

            while(str.charAt(j) != '#'){
                j++;
            }

            int len = Integer.parseInt(str.substring(i,j));
            String word = str.substring(j+1, j+1+len);

            ans.add(word);

            i = j+1+len;
        }
        return ans;
    }
}
