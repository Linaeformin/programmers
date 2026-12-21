class Solution {
    public int solution(int n) {
        int fact = 1;
        
        for (int i = 1; i <= 10; i++){
            fact *= i;
            if (fact > n) {
                return i - 1;
            }
        }
        
        return 10;
    }
}