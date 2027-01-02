class Solution {
    public int[] leftRightDifference(int[] nums) {
        
        int s1=0;
        int arr1[]=new int[nums.length];
        arr1[0]=0;
        for(int i=1;i<nums.length;i++){
            s1+=nums[i-1];
            arr1[i]=s1;

        }
        int s2=0;
        int arr2[]=new int[nums.length];
        arr2[nums.length-1]=0;
        for(int i=nums.length-2;i>=0;i--){
            s2+=nums[i+1];
            arr2[i]=s2;

        }
        int res[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
                res[i]=Math.abs(arr1[i]-arr2[i]);
                
            }
             return res;
        }
       
    }
