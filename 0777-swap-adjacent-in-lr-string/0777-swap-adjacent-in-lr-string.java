
class Solution {
    public boolean canTransform(String start, String target) {
        
        if (!start.replace("X", "").equals(target.replace("X", ""))) 
        {
            return false;
        }

        int i = 0, j = 0;
        int n = start.length();

        while (i < n && j < n) 
        {

            while (i < n && start.charAt(i) == 'X') 
            {
                i++;
            }

            while (j < n && target.charAt(j) == 'X') 
            {
                j++;
            }

            if (i == n || j == n) 
            {
                return i == n && j == n;
            }

            char ch = start.charAt(i);

            if (ch == 'L' && i < j) 
            {
                return false;
            }

            if (ch == 'R' && i > j) 
            {
                return false;
            }

            i++;
            j++;
        }

        return true;
    }
}
