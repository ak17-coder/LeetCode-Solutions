class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int cnt1 = 0, cnt2 = 0;
        int ele1 = 0, ele2 = 0;
        ArrayList<Integer> l = new ArrayList<>();

        for(int i = 0; i < nums.length; i++)
        {
            if(cnt1 == 0 && ele2 != nums[i])
            {
                cnt1++;
                ele1 = nums[i];
            }

            else if(cnt2 == 0 && ele1 != nums[i])
            {
                cnt2++;
                ele2 = nums[i];
            }

            else if(nums[i] == ele1) cnt1++;
            else if(nums[i] == ele2) cnt2++;

            else
            {
                cnt1--;
                cnt2--;
            }
        }

        cnt1 = 0;
        cnt2 = 0;

        for(int i = 0; i < nums.length; i++)
        {
            if(ele1 == nums[i]) cnt1++;
            if(ele2 == nums[i]) cnt2++;
        }

        int min = (int) (nums.length / 3) + 1;
        if(cnt1 >= min) l.add(ele1);
        if(cnt2 >= min && ele1 != ele2) l.add(ele2);
        return l;
    }
}