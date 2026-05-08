class Solution {
    public int countDistinct(int arr[]) {
        Set<Integer> distinctElements = new HashSet<>();

        for (int i : arr) {
            distinctElements.add(i);
        }

        return distinctElements.size();
    }
}
