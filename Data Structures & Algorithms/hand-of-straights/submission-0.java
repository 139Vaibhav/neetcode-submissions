class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        // hand[i] = value on i-th card
        // int groupSize
        // each group of size groupSize, and card values are increasing by 1
        // hand = [1,2,4,2,3,5,3,4], groupSize = 4
        // 1->1, 2->2, 3->2, 4->2, 5->1
        // 2 groups can be created of size=groupSize
        // [1,2,3,4] [2,3,4,5] -> true

        // TreeMap
        int n = hand.length;
        if(n%groupSize!=0) return false;

        TreeMap<Integer,Integer> mp = new TreeMap<>();
        for(int i=0;i<n;i++){
            mp.put(hand[i], mp.getOrDefault(hand[i], 0)+1);
        }
        
        while(!mp.isEmpty()){
            int first = mp.firstKey();
            for(int i=0;i<groupSize;i++){
                if(!mp.containsKey(first+i)) return false;
                int cnt = mp.get(first+i);
                if(cnt==1)
                    mp.remove(first+i);
                else
                    mp.put(first+i, cnt-1);
            }
        }
        
        return true;
    }
}
