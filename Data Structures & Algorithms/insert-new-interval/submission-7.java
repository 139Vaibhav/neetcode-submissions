class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        // [[1,3],[4,6]], newInterval = [2,5]
        // 3 parts -> 
        // 1st - end < newInterval[0] (no overlapping)
        // 2nd - start > newInterval[1] (no overlapping)
        // start = min(intervals[i][0], newInterval[0])
        // end = max(intervals[i][1], newInterval[1])
        
        int n = intervals.length;
        int i=0;
        List<int[]> l = new ArrayList<>();
        while(i<n && intervals[i][1] < newInterval[0]){
            l.add(intervals[i]);
            i++;
        }
        
        if(i<n && intervals[i][0] <= newInterval[1]){
            int start = Math.min(intervals[i][0], newInterval[0]);
            int end = Math.max(intervals[i][1], newInterval[1]);
            while(i<n && intervals[i][0]<=end){
                end = Math.max(end, intervals[i][1]);
                i++;
            }
            l.add(new int[]{start, end});
        } else{
            l.add(newInterval);
        }
        while(i<n){
            l.add(intervals[i]);
            i++;
        }
        
        int[][] ans = new int[l.size()][2];
        int idx=0;
        for(int[] x : l){
            ans[idx]=x;
            idx++;
        }
        return ans;
    }
}
