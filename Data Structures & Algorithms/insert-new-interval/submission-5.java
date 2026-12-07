class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        if(n==0){
            return new int[][]{newInterval};
        }
        List<int[]> l = new ArrayList<>();
        boolean inserted = false;
        for(int i=0;i<n;i++){
            if(intervals[i][1] < newInterval[0] || intervals[i][0] > newInterval[1]){
                l.add(new int[]{intervals[i][0], intervals[i][1]});
            }
            else if(intervals[i][1]>=newInterval[0]){
                inserted=true;
                int start = Math.min(intervals[i][0], newInterval[0]);
                int end = Math.max(intervals[i][1], newInterval[1]);
                while(i<n && intervals[i][0] <= end){
                    i++;
                }
                i=i-1;
                if(i!=n){
                    end = Math.max(end, intervals[i][1]);
                }
                else{
                    end = Math.max(end, intervals[n-1][1]);
                }
                l.add(new int[]{start, end});
            }
        }
        if(!inserted){
            for(int i=0;i<l.size();i++){
                if(l.get(i)[0] > newInterval[1]){
                    l.add(i, newInterval);
                    inserted=true;
                    break;
                }
            }
            if(!inserted){
                l.add(newInterval);
            }
        }
        int[][] ans = new int[l.size()][2];
        int i=0;
        for(int[] x : l){
            ans[i]=x;
            i++;
        }
        return ans;
    }
}
