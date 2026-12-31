class Solution {
    public int solution(int[][] dots) {
        int g = 0;
        int s = 0;
        
        for (int i = 1; i < dots.length; i++){
            if (dots[i][0] != dots[0][0]) {
                g = Math.abs(dots[0][0] - dots[i][0]);
                break;
            }
        }
        
        for (int i = 1; i < dots.length; i++){
            if (dots[i][1] != dots[0][1]) {
                s = Math.abs(dots[0][1] - dots[i][1]);
                break;
            }
        }
        
        return g * s;
    }
}