class Solution {
    public int solution(int a, int b) {
        int answer = 0;
        boolean ah = true;
        boolean bh = true;
        if (a % 2 == 0) ah = false;
        if (b % 2 == 0) bh = false;
        
        if (ah && bh) return a * a + b * b;
        else if (!ah && !bh) return Math.abs(a - b);
        else return (a + b) * 2;
    }
}