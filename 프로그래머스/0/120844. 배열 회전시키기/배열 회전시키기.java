class Solution {
    public int[] solution(int[] numbers, String direction) {
        int[] answer = new int[numbers.length];
        
        if (direction.equals("left")){
            answer[answer.length - 1] = numbers[0];
            for (int i = 0; i < answer.length - 1; i++){
                answer[i] = numbers[i + 1];
            }
        } else {
            answer[0] = numbers[numbers.length - 1];
            for (int i = 1; i < answer.length; i++){
                answer[i] = numbers[i - 1];
            }
        }
        
        return answer;
    }
}

// class Solution {
//     public int[] solution(int[] numbers, String direction) {
//         int n = numbers.length;
//         int[] answer = new int[n];
//         int move = direction.equals("left") ? 1 : n - 1;

//         for (int i = 0; i < n; i++) {
//             answer[i] = numbers[(i + move) % n];
//         }

//         return answer;
//     }
// }