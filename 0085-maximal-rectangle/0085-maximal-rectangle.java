class Solution {
    public int largestRectangleArea(int heights[]){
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
    public int maximalRectangle(char[][] matrix) {
         if (matrix.length == 0) return 0;

        // Column count
        int m = matrix[0].length;

        // Histogram array
        int[] height = new int[m];

        // Variable to track max area
        int maxArea = 0;

        // Iterate each row
        for (char[] row : matrix) {

            // Update histogram
            for (int i = 0; i < m; i++) {
                if (row[i] == '1') height[i]++;
                else height[i] = 0;
            }

            // Calculate max area
            maxArea = Math.max(maxArea, largestRectangleArea(height));
        }

        return maxArea;
    }
}