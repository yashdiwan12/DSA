class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        boolean inserted = false;

        for (int i = 0; i < intervals.length; i++) {

            int[] current = intervals[i];

            if (current[1] < newInterval[0]) {
                result.add(current);

            } else if (current[0] > newInterval[1]) {

                if (!inserted) {
                    result.add(newInterval);
                    inserted = true;
                }

                result.add(current);

            } else {
                newInterval[0] = Math.min(current[0], newInterval[0]);
                newInterval[1] = Math.max(current[1], newInterval[1]);
            }
        }

        if (!inserted) {
            result.add(newInterval);
        }

        return result.toArray(new int[result.size()][]);
    }
}