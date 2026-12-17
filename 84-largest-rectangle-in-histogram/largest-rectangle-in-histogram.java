class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> st= new Stack<>();
        int[] pse= new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                pse[i]=-1;
            }else{
                pse[i]=st.peek();
            }
            st.push(i);
        }

        st= new Stack<>();
        int[] nse= new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                nse[i]=n;
            }else{
                nse[i]=st.peek();
            }
            st.push(i);
        }

        int maxi=0;
        for(int i=0;i<n;i++){
            int ht= heights[i];
            int width= nse[i]-pse[i]-1;
            int area= ht*width;
            maxi=Math.max(maxi , area);
        }
        return maxi;
    }
}