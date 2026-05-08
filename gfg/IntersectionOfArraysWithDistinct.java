class Solution {
    public static int intersectSize(int a[], int b[]) {
        // Your code here
        int count=0;
        
        Set<Integer> set=new HashSet<>();
        
        for(int i:a){
            set.add(i);
        }
        
        for(int i:b){
            if(set.contains(i)){
                count++;
            }
        }
        
        return count;
    }
}
