class Solution {
    public int numRescueBoats(int[] people, int limit) {
        // int n= people.length;
        // int boat=1;
        // int i=0;
        // int sum=0;
        // Arrays.sort(people);
        // while(i<n){
        //     sum+=people[i];
        //     if(sum>limit){
        //         boat++;
        //         sum=people[i];
        //     }
        //     i++;
        // }
        // return boat;
        int n= people.length;
        int boat=0;
        Arrays.sort(people);

        int i=0;
        int j=n-1;
        while(i<=j){
            if(people[i]+people[j]<=limit){
                boat++;
                i++;
                j--;
            }else{
                boat++;
                j--;
            }
        }
        return boat;

    }
}