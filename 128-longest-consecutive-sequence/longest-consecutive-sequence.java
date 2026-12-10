class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        int max = 0;
        int count = 0;

        for(int it : set){
            if(!set.contains(it - 1)){
                int num = it;
                count = 1;
                while(set.contains(num + 1)){
                    count++;
                    num++;
                }
                max = Math.max(max, count);
            }
        }
        return max;
    }
}