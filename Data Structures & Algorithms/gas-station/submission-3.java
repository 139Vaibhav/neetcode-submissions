class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int n = gas.length;
        int sumGas=0, sumCost=0;
        int[] diff = new int[n];

        for(int i=0;i<n;i++){
            sumGas+=gas[i];
            sumCost+=cost[i];
            diff[i]=gas[i]-cost[i];
        }
        if(sumGas<sumCost) return -1;
        
        // gas=[5,8,2,8]
        // cost=[6,5,6,6]
        // diff=[-1,3,-4,2]
        int posAns=0;
        int totSum=0;
        for(int i=0;i<n;i++){
            totSum+=diff[i];
            if(totSum<0){
                totSum=0;
                posAns=i+1;
            }
        }
        return posAns;
    }
}
