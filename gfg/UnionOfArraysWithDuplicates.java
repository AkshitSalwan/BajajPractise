class Solution {
    public static ArrayList<Integer> findUnion(int[] a, int[] b) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        Set<Integer> set=new HashSet<>();
        
        for(int i:a){
            set.add(i);
        }
        for(int i:b){
            set.add(i);
        }
        
        res.addAll(set);
        
        return res;
    }
}
