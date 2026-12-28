#BRUTE:

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> ans = new ArrayList<>();
        boolean[] visited = new boolean[intervals.length];

        for(int i = 0; i < intervals.length; i++) {
            if(visited[i]) continue;

            int start = intervals[i][0];
            int end = intervals[i][1];

            for(int j = i + 1; j < intervals.length; j++) {

                if(intervals[j][0] <= end) {
                    end = Math.max(end, intervals[j][1]);
                    visited[j] = true;
                }
            }

            ans.add(new int[]{start, end});
        }

        return ans.toArray(new int[ans.size()][]);
    }
}

#OPTIMAL

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);

        List<int[]> ans = new ArrayList<>();

        int start = intervals[0][0];
        int end = intervals[0][1];

        for(int i = 1; i < intervals.length; i++) {

            if(intervals[i][0] <= end) {
                end = Math.max(end, intervals[i][1]);
            }
            else {
                ans.add(new int[]{start, end});

                start = intervals[i][0];
                end = intervals[i][1];
            }
        }

        ans.add(new int[]{start, end});

        return ans.toArray(new int[ans.size()][]);
    }
}
