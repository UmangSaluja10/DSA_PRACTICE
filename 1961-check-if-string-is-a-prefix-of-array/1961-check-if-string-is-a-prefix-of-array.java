class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int in = 0;
        for(int i=0;i<words.length;i++){
            for(int j=0;j<words[i].length();j++){
                if(in>=s.length())return false;
                if(s.charAt(in)!=words[i].charAt(j)){
                    return false;
                }
                in++;
            }
            if(in==s.length())return true;
        }
        return false;
    }
}