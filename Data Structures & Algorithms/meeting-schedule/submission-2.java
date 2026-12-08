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
    public boolean canAttendMeetings(List<Interval> intervals) {
        TreeMap<Integer,Integer> mp = new TreeMap<>();
        int n = intervals.size();
        if(n<=1) return true;
        
        for(Interval x : intervals){
            mp.put(x.start, mp.getOrDefault(x.start, 0)+1);
            mp.put(x.end, mp.getOrDefault(x.end, 0)-1);
        }
        int start=-1;
        int sum=0;
        for(int x : mp.keySet()){
            sum+=mp.get(x);
            if(sum > 1) return false;
        }
        return true;
    }
}
