class Solution {
    public int[] sortArray(int[] nums) {
        List<Integer> list = Arrays.stream(nums).boxed().toList();

        return list.stream().sorted().mapToInt(Integer::intValue).toArray();
    }
}