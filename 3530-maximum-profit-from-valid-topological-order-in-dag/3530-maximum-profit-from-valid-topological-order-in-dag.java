class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) 
    {
        int [] pre = new int[n]; // Prerequisites store karna
        for(int[]e : edges)
        {
            pre[e[1]] |= (1<<e[0]);  // Previous node ka bit set
        }

        int size = 1 << n;// Total subsets = 2^n

        long []dp = new long[size];// Maximum profit store karna
        Arrays.fill(dp,-1);// Unreachable states = -1

        dp[0]=0;// Starting profit = 0

        for(int mask = 0;mask < size ; mask++)
        {
            if(dp[mask] == -1)continue;// Invalid state skip

            int pos = Integer.bitCount(mask)+1;// Next position

            for(int i = 0;i < n;i++)
            {
                // Node select nahi hua + prerequisites complete
                if((mask & (1 << i))==0 && (mask & pre[i])==pre[i])
                {
                    int newMask = mask |(1<<i);// Node select
                     // Maximum profit update
                    dp[newMask] = Math.max(
                        dp[newMask],dp[mask]+(long) score[i]*pos
                    );
                }
            }
        }
        return (int)dp[size-1];// Final maximum profit
    }
}