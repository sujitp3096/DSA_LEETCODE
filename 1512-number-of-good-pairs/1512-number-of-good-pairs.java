class Solution {
    public int numIdenticalPairs(int[] nums) {
       int count=0;
       int a[]=new int[101];

       for(int i:nums) count+=a[i]++;
       
       return count;
    }
}