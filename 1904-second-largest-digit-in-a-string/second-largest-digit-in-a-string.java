class Solution {
    public int secondHighest(String s) {
        char ch[] = s.toCharArray();
        char firstMax = ' ';
        char secondMax = ' ';

        for(int i = 0; i < s.length(); i++)
        {
            if(ch[i] >= '0' && ch[i] <= '9')
            {
                if(ch[i] > firstMax)
                {
                    secondMax = firstMax;
                    firstMax = ch[i];
                }

                else if(ch[i] > secondMax && !(ch[i] == firstMax))
                {
                    secondMax = ch[i];
                }
            }
        }
        if(secondMax == ' ')
            return -1;
        return secondMax - '0';
    }
}