class Solution {
    public int largestRectangleArea(int[] heights) {
    //    int n = heights.length;
    //     int[] nse = new int[n];
    //     int[] pse = new int[n];
    //     Stack<Integer> st = new Stack<>();

    //     // Find Next Smaller Element (NSE) indices
    //     for (int i = n - 1; i >= 0; i--) {
    //         while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {
    //             st.pop();
    //         }
    //         nse[i] = st.isEmpty() ? n : st.peek();
    //         st.push(i);
    //     }

    //     st.clear();

    //     // Find Previous Smaller Element (PSE) indices
    //     for (int i = 0; i < n; i++) {
    //         while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {
    //             st.pop();
    //         }
    //         pse[i] = st.isEmpty() ? -1 : st.peek();
    //         st.push(i);
    //     }

    //     // Calculate maximum rectangle area
    //     int maxi = 0;
    //     for (int i = 0; i < n; i++) {
    //         int width = nse[i] - pse[i] - 1;
    //         maxi = Math.max(maxi, heights[i] * width);
    //     }

    //     return maxi;

    int n = heights.length;
    Stack<Integer> st = new Stack<>();
    int maxi =0;
    for(int i=0;i<n;i++){
        while(!st.isEmpty()&&heights[st.peek()]>heights[i]){
            int element = st.peek();
            st.pop();
            int nse=i;
            int pse = st.isEmpty()? -1:st.peek(); 
            maxi = Math.max(maxi,(nse-pse-1)*heights[element]);
        }
        st.push(i);

    }
    while(!st.isEmpty()){
        int nse=n;
        int element = st.peek();
        st.pop();
        int pse = st.isEmpty()?-1:st.peek();
         maxi = Math.max(maxi,(nse-pse-1)*heights[element]);
    }

return maxi;
    }
}