class Solution {
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();

        int n = a.length;
        int m = b.length;
        int i = 0, j = 0;

        while (i < n && j < m) {
            if (a[i] <= b[j]) {
                if (res.size() == 0 || a[i] != res.get(res.size() - 1)) {
                    res.add(a[i]);
                }
                i++;
            } else {
                if (res.size() == 0 || b[j] != res.get(res.size() - 1)) {
                    res.add(b[j]);
                }
                j++;
            }
        }

        while (i < n) {
            if (res.size() == 0 || a[i] != res.get(res.size() - 1)) {
                res.add(a[i]);
            }
            i++;
        }

        while (j < m) {
            if (res.size() == 0 || b[j] != res.get(res.size() - 1)) {
                res.add(b[j]);
            }
            j++;
        }

        return res;
    }
}
