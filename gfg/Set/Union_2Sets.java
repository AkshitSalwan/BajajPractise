class Solution {
    public int[] union(int a[], int b[]) {
        Set<Integer> set = new HashSet<>();

        for (int i : a) {
            set.add(i);
        }

        for (int i : b) {
              set.add(i);
        }

        int[] result = new int[set.size()];
        int index = 0;

        for (int num : set) {
            result[index++] = num;
        }

        Arrays.sort(result);
        return result;
    }
}
