class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i,j;
       int m=nums.length;
        for(i=0;i<=m-1;i++){
            for(j=i+1;j<m;j++){
                if(nums[i]+nums[j]==target){
                    return new int[]{i,j};
                }
            }
            }
        
         return new int[]{};
    }
    }
        
    
