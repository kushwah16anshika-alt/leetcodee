class Solution 
{
    public int minLights(int[] light) 
    {
        int n= light.length;
        
        int[] diff = new int[n];
        
        for(int i=0;i<n;i++)
        {
            if(light[i]>0)
            {
                int L = Math.max(0,i-light[i]);
                int R = Math.min(n-1,i+light[i]);
                
                diff[L]+=1;
                if(R+1<n)
                {
                    diff[R+1]-=1;
                }
            }
        }
            int cumsum=0;
            int result=0;

            for(int i=0;i<n;i++)
            {
                cumsum += diff[i];

                if(cumsum==0)
                {
                    result++;
                    cumsum+=1;

                    int R = Math.min(n-1,i+2);

                    if(R+1<n)
                    {
                        diff[R+1]-=1;
                    }
                }
            }
            return result;
        
    }
}