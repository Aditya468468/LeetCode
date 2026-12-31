class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) 
    {
        unordered_map<string,int> mp;

        for(int i=0;i<arr.size();i++)
        {
            string s=arr[i];
            mp[s]++;
        }

        int distinct=0;

        for(int i=0;i<arr.size();i++)
        {
            string s=arr[i];
            if(mp[s]==1)
            {
                distinct++;
            }
            if(distinct==k) return s;
        }

        return "";
        
    }
};