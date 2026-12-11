class Solution {
    Map<Integer,Integer> parent = new HashMap<>();
    public int find(int x){
        parent.putIfAbsent(x,x);
        if(parent.get(x)!=x){
            parent.put(x,find(parent.get(x)));
        }
        return parent.get(x);
    }
    public boolean union(int a,int b){
        int pa = find(a);
        int pb = find(b);
        if(pa==pb){
            return false;
        }
        parent.put(pa,pb);
        return true;
    }
    public int minOperations(int[] nums) {
        int ans = 0;
         int n = nums.length;
        for(int i=0;i<n/2;i++){
            if(nums[i]!=nums[n-1-i]){
                if(union(nums[i],nums[n-1-i]))ans++;
            }
        }
        return ans;
    }
}