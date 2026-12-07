class Solution {
    public String decryptMessage(String s) {
        String[] arr = s.split(" ");
        StringBuilder res = new StringBuilder();
        for(int i = 0; i < arr.length; i++){
            String[] part = arr[i].split("#");
            String str = part[0];
            int key = Integer.parseInt(part[1]) % 26;
            for(int j = 0; j < str.length(); j++){
                char ch = str.charAt(j);
                char decrypt = (char) ('a' + (ch - 'a' - key + 26) % 26);
                res.append(decrypt);
            }
            if(i < arr.length - 1){
                res.append(" ");
            }
        }
        return res.toString();
    }
}