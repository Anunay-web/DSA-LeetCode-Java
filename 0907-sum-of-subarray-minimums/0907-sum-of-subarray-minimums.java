class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        long mod = 1000000007L;
        int prev[] = findPrev(arr);
        int next[] = findNext(arr);
        long ans = 0;
        for(int i = 0; i < n; i++){
            int leftChoice = i - prev[i];
            int rightChoice = next[i] - i;
            long contribution = (leftChoice * arr[i]) % mod;
            contribution = (contribution * rightChoice) % mod;
            ans = (ans + contribution) % mod;
        }
        return (int) ans;

    }
    public int[] findPrev(int[] arr){
        int n = arr.length;
        int ans[] = new int[n];
        Stack<Integer> st = new Stack<>();
        Arrays.fill(ans, -1);
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }
    public int[] findNext(int[] arr){
        int n = arr.length;
        int ans[] = new int[n];
        Arrays.fill(ans, n);
        Stack<Integer> st = new Stack<>();
        for(int i = n - 1; i >= 0; i--){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }


}