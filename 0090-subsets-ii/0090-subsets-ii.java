class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        HashMap<List<Integer>, Integer> map = new HashMap<>();

        Arrays.sort(nums);

        subsetfunc(nums, ans, 0, new ArrayList<>(), map);

        return ans;
    }

    public void subsetfunc(int[] nums, List<List<Integer>> ans,
                           int indx, List<Integer> sublist,
                           HashMap<List<Integer>, Integer> map) {

        List<Integer> key = new ArrayList<>(sublist);

        if (!map.containsKey(key)) {
            ans.add(new ArrayList<>(sublist));
            map.put(key, 1);
        }

        for (int i = indx; i < nums.length; i++) {

            sublist.add(nums[i]);

            subsetfunc(nums, ans, i + 1, sublist, map);

            sublist.remove(sublist.size() - 1);
        }
    }
}