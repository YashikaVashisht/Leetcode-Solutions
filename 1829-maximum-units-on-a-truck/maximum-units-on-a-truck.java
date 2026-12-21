class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a,b)-> b[1]-a[1]);
        int total=0;
        for(int[] box:boxTypes){
            int count=box[0];
            int units= box[1];
            if(truckSize >= count){
                total+=count*units;
                truckSize-=count;
            }else{
                total+=truckSize * units;
                truckSize=0;
            }
        }
        return total; 
    }
}