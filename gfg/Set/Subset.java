class Solution {
    public boolean isSubset(int a[], int b[]) {
        Set<Integer> setA = new HashSet<>();

        for (int i : a) {
            setA.add(i);
        }

        for (int i : b) {
            if (!setA.contains(i)) {
                  return false;
            }
        }

        return true;
    }
}
