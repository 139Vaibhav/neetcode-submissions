class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> l = new ArrayList<>();
        int n = intervals.length;
        if(n<=1) return intervals;
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0], b[0]));
        // for(int[] x : intervals){
        //     System.out.println(x[0]+" "+x[1]);
        // }
        int start = intervals[0][0];
        int end = intervals[0][1];
        for(int i=0;i<n;i++){
            if(intervals[i][1]<start || intervals[i][0] > end){
                l.add(intervals[i]);
            } // no overlap
            else{
                start = Math.min(start, intervals[i][0]);
                end = Math.max(end, intervals[i][1]);
                while(i<n && intervals[i][0]<=end){
                    end = Math.max(end, intervals[i][1]);
                    i++;
                }
                
                l.add(new int[]{start, end});
                if(i<n){
                    start = intervals[i][0];
                    end = intervals[i][1];
                }
                i=i-1;
            }
        }
        int ans[][] = new int[l.size()][2];
        int idx=0;
        for(int[] x : l){
            ans[idx]=x;
            idx++;
        }
        return ans;
    }
}
