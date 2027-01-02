class Solution {
    public int[] getConcatenation(int[] nums) {
        int ans[]=new int[2*nums.length];
        int k=0;
for(int i=0;i<nums.length;i++){
    ans[k]=nums[i];
    k++;
}
for(int j=0;j<nums.length;j++){
ans[k]=nums[j];
k++;
}return ans;
    }
}