class Solution {
    public int sumOfDigits(int num){
        num = Math.abs(num);
        int sum = 0;
        while(num>0){
            sum+=num%10;
            num = num/10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        HashMap<Integer,Integer> map = new HashMap<>();
        long count = 0;
        int n = nums.length;
        d = Math.max(d,1);
        for(int j=d;j<n;j++){
            int index = j-d;
            int previousSum = sumOfDigits(nums[index]);
            map.put(previousSum,map.getOrDefault(previousSum,0)+1);
            int currentSum = sumOfDigits(nums[j]);
            count+=map.getOrDefault(currentSum,0);
        }
        return count;
    }
}