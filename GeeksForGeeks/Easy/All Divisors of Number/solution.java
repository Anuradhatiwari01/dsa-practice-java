class Solution {
    public ArrayList<Integer> getDivisors(int n) {
        ArrayList<Integer> smaller = new ArrayList<>();
        ArrayList<Integer> larger = new ArrayList<>();
        
        for(int i = 1; i <= n/i; i++){
            if(n%i == 0){
                smaller.add(i);
                
                if(i != n/i){
                    larger.add(n/i);
                }
            }
        }
        Collections.reverse(larger);
        smaller.addAll(larger);
        
        return smaller;
    }
}