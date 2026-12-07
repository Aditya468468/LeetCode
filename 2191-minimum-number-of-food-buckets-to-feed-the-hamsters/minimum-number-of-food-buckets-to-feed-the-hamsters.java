
class Solution {
    public int minimumBuckets(String hamsters) 
    {
        //Lets use a greedy approach
        //First i will see--> The empty idx can satsify how many hamsters

        if(hamsters.length()==1) 
        {
            if(hamsters.charAt(0)=='H') return -1;
            else
            {
                return 0;
            }
        }

        StringBuilder str=new StringBuilder(hamsters);
        List<Integer> hamIdx=new ArrayList<>();

        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch=='H')
            {
                hamIdx.add(i);
                continue;
            }
            if(i==0)
            {
                if(str.charAt(i+1)=='H')
                {
                    str.setCharAt(i,'1');
                }

            }
            else if(i==str.length()-1)
            {
                if(str.charAt(i-1)=='H')
                {
                    str.setCharAt(i,'1');
                }

            }
            else
            {
                if(str.charAt(i-1)=='H' && str.charAt(i+1)=='H')
                {
                    str.setCharAt(i,'2');
                }
                else if(str.charAt(i-1)=='H')
                {
                    str.setCharAt(i,'1');
                }
                else if(str.charAt(i+1)=='H')
                {
                    str.setCharAt(i,'1');
                }

            }
        }

        //Now String will have all the satisfaction values

        if(hamIdx.size()==0) return 0;

        int ans=0;
 
        int i=0;
        while(i<hamIdx.size())
        {
            int currIdx= hamIdx.get(i);

            if(currIdx==0)
            {
                if(str.charAt(currIdx+1)!='1' && str.charAt(currIdx+1)!='2')
                {
                    return -1;
                }
                if(str.charAt(currIdx+1)=='1')
                {
                    ans+=1;
                    i+=1;
                }
                else if(str.charAt(currIdx+1)=='2')
                {
                    ans+=1;
                    i+=2;
                }
            }
            else if(currIdx==str.length()-1)
            {
                if(str.charAt(currIdx-1)!='1' && str.charAt(currIdx-1)!='2')
                {
                    return -1;
                }
                if(str.charAt(currIdx-1)=='1')
                {
                    ans+=1;
                    i+=1;
                }
                else if(str.charAt(currIdx-1)=='2')
                {
                    ans+=1;
                    i+=2;
                }
            }
            else
            {
                if(str.charAt(currIdx+1)!='1' && str.charAt(currIdx+1)!='2' && str.charAt(currIdx-1)!='1' && str.charAt(currIdx-1)!='2')
                {
                    return -1;
                }
                char x=str.charAt(currIdx-1); //left
                char y=str.charAt(currIdx+1); //right
                
                if(x=='2' && y=='2') //If both are 2--> satisfy a newer one, so we move i+=2
                {
                    ans+=1;
                    i+=2;
                }
                else if(x=='2')
                {
                    ans+=1;
                    i+=1;
                }
                else if(y=='2')
                {
                    ans+=1;
                    i+=2;
                }
                else
                {
                    ans+=1;
                    i+=1;
                }

            }

        }

        return ans;
    }
}
