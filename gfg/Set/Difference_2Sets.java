class Solution {
    public int[] difference(int a[], int b[]) {
        Set<Integer> set2 = new HashSet<>();
        List<Integer> resultList = new ArrayList<>();

        for (int i : b) {
            set2.add(i);
        }

        for (int i : a) {
            if (!set2.contains(i)) {
                  resultList.add(i);
            }
        }

        int[] result = new int[resultList.size()];
        int index = 0;

        for (int num : resultList) {
            result[index++] = num;
        }

        return result;
    }
}
