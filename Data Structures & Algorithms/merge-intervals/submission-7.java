class Solution {
    public int[][] merge(int[][] intervals) {
        TreeMap<Integer,Integer> mp = new TreeMap<>();
        int n = intervals.length;
        for(int[] x : intervals){
            mp.put(x[0], mp.getOrDefault(x[0],0) + 1);
            mp.put(x[1], mp.getOrDefault(x[1],0) - 1);
        }
        List<int[]> ans = new ArrayList<>();
        int start = -1;
        int sum = 0;

        for(int x : mp.keySet()){
            if(start==-1){
                start = x;
            }
            sum+=mp.get(x);
            // System.out.println(x+" "+mp.get(x)+" sum= "+sum);
            if(sum==0){
                ans.add(new int[]{start,x});
                start=-1;
            }
        }
        return ans.toArray(new int[ans.size()][2]);
    }
}
