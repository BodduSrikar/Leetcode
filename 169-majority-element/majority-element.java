class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int count=0;
        int key=nums[0];
        for(int i=0;i<n;i++){
            if(nums[i]==key){
                count++;
            }else count--;

            if(count==0){
                key=nums[i];
                count++;
            }
        }
        return key;
    }
}