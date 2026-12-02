class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        //Solution 1 : Frequency Matrix Method.
        // TC - O(n)
        // Sc - O(26) ie O(1)

        int [] count = new int[26];

        for(int i = 0; i<s.length(); i++){
            int c1 = s.charAt(i);
            int c2 = t.charAt(i);

            count[c1 - 'a']++;
            count[c2 - 'a']--;
        }

        for(int f=0; f<count.length; f++){
            if(count[f] != 0){
                return false;
            }
        }

        return true;
    }
}
