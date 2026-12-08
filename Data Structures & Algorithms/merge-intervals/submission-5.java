class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        if(n<=1) return intervals;

        // Sort the input
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0], b[0]));

        List<int[]> l = new ArrayList<>();
        int[] current = intervals[0];
        l.add(current);
        for(int[] next : intervals){
            if(next[0] <= current[1]){
                current[1] = Math.max(next[1], current[1]);
            } else{
                current=next;
                l.add(current);
            }
        }

        return l.toArray(new int[l.size()][2]);
    }
}
