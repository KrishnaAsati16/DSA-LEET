class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList();
        if(nums == null){
            return result;
        }
        Arrays.sort(nums);
        helper(result, nums, (long)target, 4, 0, new ArrayList());
        return result;
    }

    private void helper(List<List<Integer>> result, int[] nums, long target, int count, int idx, List<Integer> subR){
        if(count==2){
                int k = idx;
                int l = nums.length-1;
                while(k<l){
                    long sum = (long)nums[k]+nums[l];
                    if(sum == target){
                        subR.add(nums[k]);
                        subR.add(nums[l]);
                        result.add(new ArrayList(subR));
                        subR.remove(subR.size()-1);
                        subR.remove(subR.size()-1);
                        k++;
                        l--;
                        while(k<l && nums[k]==nums[k-1]){ 
                            k++;
                        }
                        while(k<l && nums[l]==nums[l+1]){
                            l--;
                        }
                    } else if(sum>target){
                        l--;
                    } else {
                        k++;
                    }
                }
            
        } else {
            for(int i=idx; i<nums.length; i++){
                if(i != idx && nums[i]==nums[i-1]){
                    continue;
                }
                subR.add(nums[i]);
                helper(result, nums, target-nums[i], count-1, i+1, subR);
                subR.remove(subR.size()-1);
            }
        }  
    }
}