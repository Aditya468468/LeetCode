class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) 
    {
        unordered_map<int,bool> map;

        for(int i=0;i<bulbs.size();i++)
        {
            int bulbId=bulbs[i];

            if(map.find(bulbId)==map.end())
            {
                map[bulbId]=true; // new bulb will be switched on
            }
            else
            {
                if(map[bulbId])
                {
                    map[bulbId]=false;
                }
                else
                {
                    map[bulbId]=true;
                }
            }
        }

        vector<int> ans;
        
        for(auto it:map)
        {
            int bulb=it.first;
            bool state=it.second;

            if(state)
            {
                ans.push_back(bulb);
            }
        }

        sort(ans.begin(),ans.end());

        return ans;
        
    }
};