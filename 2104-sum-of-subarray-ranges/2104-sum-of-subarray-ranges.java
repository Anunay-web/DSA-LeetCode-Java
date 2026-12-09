class Solution {

    // Function to find the indices of next smaller elements.
    private int[] findNSE(int[] arr) {
        
        // Size of array.
        int n = arr.length;
        
        // To store the answer.
        int[] ans = new int[n];
        
        // Stack.
        Stack<Integer> st = new Stack<>();
        
        // Start traversing from the back.
        for(int i = n - 1; i >= 0; i--) {
            
            // Get the current element.
            int currEle = arr[i];
            
            // Remove elements that are not smaller.
            while(!st.isEmpty() && arr[st.peek()] >= currEle) {
                st.pop();
            }
            
            // Store the next smaller element index.
            ans[i] = !st.isEmpty() ? st.peek() : n;
            
            // Push the current index into the stack.
            st.push(i);
        }
        
        // Return the answer.
        return ans;
    }

    // Function to find the indices of next greater elements.
    private int[] findNGE(int[] arr) {
        
        // Size of array.
        int n = arr.length;
        
        // To store the answer.
        int[] ans = new int[n];
        
        // Stack.
        Stack<Integer> st = new Stack<>();
        
        // Start traversing from the back.
        for(int i = n - 1; i >= 0; i--) {
            
            // Get the current element.
            int currEle = arr[i];
            
            // Remove elements that are not greater.
            while(!st.isEmpty() && arr[st.peek()] <= currEle) {
                st.pop();
            }
            
            // Store the next greater element index.
            ans[i] = !st.isEmpty() ? st.peek() : n;
            
            // Push the current index into the stack.
            st.push(i);
        }
        
        // Return the answer.
        return ans;
    }

    // Function to find the indices of previous smaller or equal elements.
    private int[] findPSEE(int[] arr) {
        
        // Size of array.
        int n = arr.length;
        
        // To store the answer.
        int[] ans = new int[n];
        
        // Stack.
        Stack<Integer> st = new Stack<>();
        
        // Traverse on the array.
        for(int i = 0; i < n; i++) {
            
            // Get the current element.
            int currEle = arr[i];
            
            // Remove elements that are greater.
            while(!st.isEmpty() && arr[st.peek()] > currEle) {
                st.pop();
            }
            
            // Store the previous smaller or equal index.
            ans[i] = !st.isEmpty() ? st.peek() : -1;
            
            // Push the current index into the stack.
            st.push(i);
        }
        
        // Return the answer.
        return ans;
    }

    // Function to find the indices of previous greater or equal elements.
    private int[] findPGEE(int[] arr) {
        
        // Size of array.
        int n = arr.length;
        
        // To store the answer.
        int[] ans = new int[n];
        
        // Stack.
        Stack<Integer> st = new Stack<>();
        
        // Traverse on the array.
        for(int i = 0; i < n; i++) {
            
            // Get the current element.
            int currEle = arr[i];
            
            // Remove elements that are smaller.
            while(!st.isEmpty() && arr[st.peek()] < currEle) {
                st.pop();
            }
            
            // Store the previous greater or equal index.
            ans[i] = !st.isEmpty() ? st.peek() : -1;
            
            // Push the current index into the stack.
            st.push(i);
        }
        
        // Return the answer.
        return ans;
    }

    // Function to find the sum of minimum values in all subarrays.
    private long sumSubarrayMins(int[] arr) {
        
        // Find the next smaller and previous smaller or equal indices.
        int[] nse = findNSE(arr);
        int[] psee = findPSEE(arr);
        
        // Size of array.
        int n = arr.length;
        
        // To store the sum.
        long sum = 0;
        
        // Traverse on the array.
        for(int i = 0; i < n; i++) {
            
            // Count of possible left boundaries.
            long left = i - psee[i];
            
            // Count of possible right boundaries.
            long right = nse[i] - i;
            
            // Count of subarrays where current element is minimum.
            long freq = left * right;
            
            // Contribution of the current element.
            long val = freq * arr[i];
            
            // Update the sum.
            sum += val;
        }
        
        // Return the computed sum.
        return sum;
    }

    // Function to find the sum of maximum values in all subarrays.
    private long sumSubarrayMaxs(int[] arr) {
        
        // Find the next greater and previous greater or equal indices.
        int[] nge = findNGE(arr);
        int[] pgee = findPGEE(arr);
        
        // Size of array.
        int n = arr.length;
        
        // To store the sum.
        long sum = 0;
        
        // Traverse on the array.
        for(int i = 0; i < n; i++) {
            
            // Count of possible left boundaries.
            long left = i - pgee[i];
            
            // Count of possible right boundaries.
            long right = nge[i] - i;
            
            // Count of subarrays where current element is maximum.
            long freq = left * right;
            
            // Contribution of the current element.
            long val = freq * arr[i];
            
            // Update the sum.
            sum += val;
        }
        
        // Return the computed sum.
        return sum;
    }

    // Function to find the sum of all subarray ranges.
    public long subArrayRanges(int[] nums) {
        
        // Return maximum contribution minus minimum contribution.
        return sumSubarrayMaxs(nums) - sumSubarrayMins(nums);
    }
}
