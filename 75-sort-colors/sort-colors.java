class Solution {
    public void sortColors(int[] nums) {

        int n = nums.length;
        int left = 0;
        int current = 0;
        int right = n - 1;

        for(int i = 0; i < nums.length; i++)
        {
            if(nums[current] == 0)
            {
                int temp = nums[left];
                nums[left] = nums[current];
                nums[current] = temp; 
                left++;
                current++;
            }

            else if(nums[current] == 2)
            {
                int temp = nums[current];
                nums[current] = nums[right];
                nums[right] = temp;  
                right--;
            }

            else
                current++;
        }
    }
}