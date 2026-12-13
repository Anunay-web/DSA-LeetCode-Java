class Solution {
    public String removeKdigits(String num, int k) {
        int n = num.length();
        if (n == k) {
            return "0";
        }
        if (k == 0) {
            return num;
        }
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && k > 0 && st.peek() > num.charAt(i)) {
                st.pop();
                k--;
            }
            st.push(num.charAt(i));
        }
        while (k > 0) {
            st.pop();
            k--;
        }
        StringBuilder res = new StringBuilder();
        while (!st.isEmpty()) {
            res.append(st.pop());
        }
        res.reverse();
        int i = 0;
        while (i < res.length() && res.charAt(i) == '0') {
            i++;
        }

        res.delete(0, i);
        return res.length() == 0 ? "0" : res.toString();
    }
}
