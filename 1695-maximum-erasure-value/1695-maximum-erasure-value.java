import java.util.*;

class Solution 
{
    public int maximumUniqueSubarray(int[] nums) 
    {
        int left = 0;
        int right = 0;
        int sum = 0;
        int maxsum = 0;

        HashSet<Integer> set = new HashSet<>();

        while(right < nums.length)
        {
            while(set.contains(nums[right]))
            {
                set.remove(nums[left]);
                sum -= nums[left];
                left++;
            }

            set.add(nums[right]);
            sum += nums[right];

            maxsum = Math.max(maxsum, sum);

            right++;
        }

        return maxsum;
    }
}