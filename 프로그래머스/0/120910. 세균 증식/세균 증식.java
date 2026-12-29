class Solution {
    public int solution(int n, int t) {
        for (int i = 1; i <= t; i++){
            n *= 2;
        }
        return n;
    }
}

// 비트 연산자
// class Solution {
//     public int solution(int n, int t) {
//         int answer = 0;

//         answer = n << t;

//         return answer;
//     }
// }