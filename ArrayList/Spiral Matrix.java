class Solution {
public:
    vector<int> spiralOrder(vector<vector<int>>& matrix) {
        int m = matrix.size();
        int n = matrix[0].size();
        int srow =0, erow = m-1, scol =0, ecol =n-1;
        vector<int>result;
    
    while(srow<=erow && scol<=ecol){
        // top
        for(int j =scol;j<=ecol;j++){
            result.push_back(matrix[srow][j]);
        }
        // rigth
        for(int i=srow+1;i<=erow;i++){

            result.push_back(matrix[i][ecol]);
        }
        // bottom
        for(int j= ecol-1;j>=scol;j--){
            if(srow ==erow){
                break;
            }
            result.push_back(matrix[erow][j]);
        }
        // left
        for(int i= erow-1;i>=srow+1;i--){
             if(scol ==ecol){
                break;
            }
            result.push_back(matrix[i][scol]);
        }
        srow++;erow--;
        scol++,ecol--;
    }
    return result;
    }
};
