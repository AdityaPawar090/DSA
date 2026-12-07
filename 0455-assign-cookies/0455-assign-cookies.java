class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int n = g.length;
        int m = s.length;
        int low = 0;
        int high = 0;
        Arrays.sort(g);
        Arrays.sort(s);

        while(low < m && high < n) {
            if(g[high] <= s[low]) {
                high = high + 1;
            }
            low = low + 1;
        }
        return high;
    }
}