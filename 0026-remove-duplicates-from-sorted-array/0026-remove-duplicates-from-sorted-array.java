class Solution {
    public int removeDuplicates(int[] nums) {
        int k=0;
        
        for(int i=0;i<nums.length;i++)
        {
           
            if(i<nums.length-1){
             if(nums[i]!=nums[i+1])
                 {
                    nums[k]=nums[i];
                    k++;
                   
                 }
            }
                    else if(i==nums.length-1)
                    {
                        nums[k]=nums[i];
                        k++;
                    }
                 
                 
          
                 
            }
            return k;
            
            
        }
    }
