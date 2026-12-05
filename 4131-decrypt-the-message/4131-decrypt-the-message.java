class Solution {
    public String decryptMessage(String s) {
        String[] tokens = s.split(" ");
        StringBuilder res = new StringBuilder();
        for(String token: tokens){
            int hash = token.indexOf('#');
            String word = token.substring(0,hash);
            int key = Integer.parseInt(token.substring(hash+1));
            key = key%26;
            for(int i=0;i<word.length();i++){
                char ch = word.charAt(i);
                char decrypted = (char) ('a'+(ch-'a'-key+26)%26);
                res.append(decrypted);
            }
            res.append(" ");
        }
        return res.toString().trim();
    }
}