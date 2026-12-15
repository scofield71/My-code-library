class Solution {
    public int minTaps(int n, int[] ranges) {
        int[] arr = new int[n+1];
        for (int i=0;i<=n;i++) arr[i]=0;
        for (int i=0;i<ranges.length;i++) {
            int start = Math.max(0,i-ranges[i]);
            int end = Math.min(n,i+ranges[i]);
            arr[start] = Math.max(arr[start],end);
        }
        // for(int i=0;i<=n;i++) System.out.print(arr[i] + " ");
        // System.out.print("\n");
        int maxTaps = 0;
        int maxValue = 0;
        int curReach = 0;
        for(int i=0;i<=n;i++) {
            if (curReach>=i) {
                maxValue = Math.max(maxValue,arr[i]);
            } else if (maxValue>=i){
                maxTaps++;
                curReach = maxValue;
                maxValue = Math.max(maxValue,arr[i]);
            } else {
                return -1;
            }
        }
        return maxTaps;
    }
}