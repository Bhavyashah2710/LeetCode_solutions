class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>());
        for (int num : nums) {
            int n = ans.size();
            for (int i = 0; i < n; i++) {
                List<Integer> javab = new ArrayList<>(ans.get(i));
                javab.add(num);
                ans.add(javab);
            }
        }
        return ans;
    }
}