class Solution {
    public List<List<Integer>> findPrimePairs(int n) {
        List<List<Integer>> result = new ArrayList<>();
        for(int i=2; i<=n/2; i++){
            int j = n-i;

            if(isPrime(i) && isPrime(j)){
                result.add(Arrays.asList(i,j));
            }
        }
        return result;
    }
    public boolean isPrime(int num){
        if(num < 2){
            return false;
        }
        for(int i = 2; i*i <= num; i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
}