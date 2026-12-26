class Solution {
    public int solution(int[] sides) {
        int a = sides[0];
        int b = sides[1];
        int c = sides[2];
        
        if (a + b <= c) return 2;
        if (b + c <= a) return 2;
        if (a + c <= b) return 2;
        return 1;
    }
}