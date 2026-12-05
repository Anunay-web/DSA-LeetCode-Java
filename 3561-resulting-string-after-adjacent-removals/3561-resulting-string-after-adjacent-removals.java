class Solution {
    public String resultingString(String s) {
        Stack<Integer> st = new Stack<>();
        for(char ch : s.toCharArray()){
            int curr = ch - 'a';
            if(!st.isEmpty()){
                if(Math.abs(st.peek() - curr) == 1 || Math.abs(st.peek() - curr) == 25){
                    st.pop();
                    continue;
                }
            }
            st.push(curr);
        }
        StringBuilder str = new StringBuilder();
        for(int n : st){
            str.append((char) (n + 'a'));
        }
        return str.toString();
    }
}