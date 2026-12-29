class Solution {
    public int solution(int n) {
        int answer = 0;
        String s = String.valueOf(n);
        
        for (int i = 0; i < s.length(); i++){
            answer += s.charAt(i) - '0';
        }

        return answer;
    }
}

// class Solution {
//     public int solution(int n) {
//         int answer = 0;

//         while (n > 0) {
//             answer += n % 10;
//             n /= 10;
//         }

//         return answer;
//     }
// }

// class Solution {
//     public int solution(int n) {
//         return String.valueOf(n)
//                      .chars()
//                      .map(a -> a - '0')
//                      .sum();
//     }
// }