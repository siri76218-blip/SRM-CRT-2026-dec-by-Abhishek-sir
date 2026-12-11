class Solution {
public:
    vector<int> findMissingAndRepeatedValues(vector<vector<int>>& grid) {
        vector<int> ans;
        unordered_set<int> s;
        int n = grid.size();
        int a, b;

        // Step 1: scan the whole grid, find the repeated number
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(s.find(grid[i][j]) != s.end()){
                    a = grid[i][j];
                }
                else{
                    s.insert(grid[i][j]);
                }
            }
        }

        // Step 2: NOW that s is fully built, find the missing number
        for(int num = 1; num <= n*n; num++) {
            if(s.find(num) == s.end()){
                b = num;
                break;
            }
        }

        ans.push_back(a);
        ans.push_back(b);
        return ans;
    }
};