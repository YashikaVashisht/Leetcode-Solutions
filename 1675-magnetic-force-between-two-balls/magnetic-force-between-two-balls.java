class Solution {
    public boolean helper(int[] arr, int m , int dist){
        int count=1;
        int prev=arr[0]; //place one ball
        for(int i=1;i<arr.length;i++){
            if(arr[i]-prev>=dist){
                count++;
                prev=arr[i];
            }
        }
        if(count>=m) return true;
        else return false;
    }
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n = position.length;
        int l=1;
        int r = position[n-1]- position[0]; 
        int res=0;
        while(l<=r){
            int mid=(l+r)/2;
            boolean call= helper(position,m, mid);
            if(call==true){
                res= mid;   
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return res;
        
    }
}