class Solution {
public:
    int removeDuplicates(vector<int>& nums) {
        set<int> s;

        for(int x : nums){
             s.insert(x);
        }

        int j = 0;
        for(auto i=s.begin(); i!=s.end(); i++){
            nums[j++] = *i;
        }

        return s.size();
    }
};