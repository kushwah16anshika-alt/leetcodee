class Solution {
    public int[] getConcatenation(int[] nums) 
    {
        int n=nums.length;
        int [] tn=new int [2*n];
        
        for(int i=0;i<nums.length;i++)
        {
            tn[i]=nums[i];
            tn[i+n]=nums[i];
        }
        return tn;
    }
}