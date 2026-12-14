class NumArray {
    int []res;

    public NumArray(int[] nums) {
      int n=nums.length;
      res = new int[n];
      int sum=0;
      for (int i=0;i<n;i++)
      {
        sum+=nums[i];
        res[i]=sum;
      }  
    }
    
    public int sumRange(int left, int right) {
        if (left==0)
        {
            return res[right];
        }
        else
        {
            int score= res[right]-res[left-1];
            return score;
        }
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */