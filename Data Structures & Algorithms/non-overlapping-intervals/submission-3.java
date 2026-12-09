class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        // min #of intervals to make it non-overlapping
        // This is equivalent to max length of non-overlapping 
        
        // sort in ascending order of the start time and find out how many non-overlapping can be found
        // if 2 intervals are overlapping, then select the one with the min end time
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));
        int cnt=0;
        int end = intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]<end){
                cnt++;
                end = Math.min(end, intervals[i][1]);
            }
            else{
                end = intervals[i][1];
            }
        }
        return cnt;
    }
}
