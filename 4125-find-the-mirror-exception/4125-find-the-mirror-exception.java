class Solution {
    public int reverse(int n){
        int rev = 0;
        while(n!=0){
            int d = n%10;
            rev = rev*10+d;
            n = n/10;
        }
        return rev;
    }
    public int findMirrorException(int[] nums) {
        int mirror = -1;
        HashSet<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        for(int i=0;i<nums.length;i++){
            if(!set.contains(reverse(nums[i]))){
                mirror = nums[i];
                break;
            }
        }
        return mirror;
    }
}