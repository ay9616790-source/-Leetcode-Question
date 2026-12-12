class Solution {
    public long maxProduct(int[] nums) {
        long first=0;
        long sec=0;
        long third=0;
        for(int i=0;i<nums.length;i++){
            if(Math.abs(first)<Math.abs(nums[i])){

             third=sec;
             sec=first;
             first=nums[i];
            }else if(Math.abs(nums[i])>Math.abs(sec)){
                third=sec;
                sec=nums[i];
            }else if(Math.abs(nums[i])>Math.abs(third)){
                third=nums[i];
            }
            
        }
        long max=first*sec*third;
       max=Math.max(first*sec*100000,Math.max(first*sec*-100000,max));
       max=Math.max(first*100000*third,Math.max(first*-100000*third,max));
       max=Math.max(100000*sec*third,Math.max(-100000*sec*third,max));
       return max;
    }
}