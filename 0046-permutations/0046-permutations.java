class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        helper(nums, new ArrayList<>(), res);
        return res;
    }
    private void helper(int[] nums, List<Integer> comb, List<List<Integer>> res) {
        if (comb.size() == nums.length) {
            res.add(new ArrayList<>(comb));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (comb.contains(nums[i])) continue;
            comb.add(nums[i]);
            helper(nums, comb, res);
            comb.remove(comb.size() - 1);
        }
    }
}