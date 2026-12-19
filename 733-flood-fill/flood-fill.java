class Solution {
    class Pair{
        int i ;
        int j;
        Pair(int i , int j){
            this.i=i;
            this.j=j;
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n = image.length;
        int m = image[0].length;
        Queue<Pair> q= new LinkedList<>();
        int start= image[sr][sc];
        if(start==color) return image;

        image[sr][sc] = color; 
        q.offer(new Pair(sr,sc));

        int[][] direct= {{1,0},{0,1},{-1,0},{0,-1}};
        while(!q.isEmpty()){
            int size= q.size();
            for(int k=0;k<size;k++){
                Pair curr= q.poll();
                int i=curr.i;
                int j = curr.j;
                for(int[] d: direct){
                    int newI= i+d[0];
                    int newJ= j+d[1];
                    if(newI >=0 && newJ>=0 && newI<n && newJ<m && image[newI][newJ]==start){
                        image[newI][newJ]= color;
                        q.offer(new Pair(newI, newJ));
                    }
                }
            }
        }
        return image;

    }
}