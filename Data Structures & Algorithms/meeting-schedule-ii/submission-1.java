/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        TreeMap<Integer,Integer> mp = new TreeMap<>();
        int n = intervals.size();
        if(n<=1) return intervals.size();
        
        for(Interval x : intervals){
            mp.put(x.start, mp.getOrDefault(x.start, 0)+1);
            mp.put(x.end, mp.getOrDefault(x.end, 0)-1);
        }
        int sum=0;
        int maxSum=0;
        for(int x : mp.values()){
            sum+=x;
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
}
