class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        if (nums == null || nums.length == 0) {
            return List.of(new ArrayList());
        }
        List<List<Integer>> res = new ArrayList();
        res.add(new ArrayList<>());
        for (int n : nums) {
            int l = res.size();
            for (int i = 0; i < l; i++) {
                List<Integer> nList = new ArrayList(res.get(i));
                nList.add(n);
                res.add(nList);
            }
        }
        return res;
    }
}
