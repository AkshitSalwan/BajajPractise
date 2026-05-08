class Solution {
    public int[] intersection(int a[], int b[]) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> resultSet = new HashSet<>();

        for (int i : a) {
            set1.add(i);
        }

        for (int i : b) {
            if (set1.contains(i)) {
                  resultSet.add(i);
            }
        }

        int[] result = new int[resultSet.size()];
        int index = 0;

        for (int num : resultSet) {
              result[index++] = num;
        }

        Arrays.sort(result);
        return result;
    }
}
