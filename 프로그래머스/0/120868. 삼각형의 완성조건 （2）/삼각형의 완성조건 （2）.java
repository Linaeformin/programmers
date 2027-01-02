class Solution {
    public int solution(int[] sides) {
        int answer = 0;
        
        // 1. 최소 최대값
        int big = Math.max(sides[0], sides[1]); 
        int small = Math.min(sides[0], sides[1]);
        
        // 2. 가장 긴 변이 big인 경우
        for (int i = 1; i <= big; i++){
            if (i > big - small) answer++;
        }
        
        // 3. 나머지 한 변이 가장 긴 변인 경우
        for (int i = 1; i < big + small; i++) {
            if (i > big) answer++;
        }

        return answer;
    }
}

// class Solution {
//     public int solution(int[] sides) {
//         return Math.min(sides[0], sides[1]) * 2 - 1;
//     }
// }