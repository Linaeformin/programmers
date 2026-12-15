class Solution {
    public int[] solution(int[] emergency) {
        int[] answer = new int[emergency.length];
        
        for (int i = 0; i < answer.length; i++){
            int max_index = -1;
            int max_value = 0;
            
            for (int j = 0; j < answer.length; j++){
                if (max_value <= emergency[j]){
                    max_value = emergency[j];
                    max_index = j;
                }
            }
            emergency[max_index] = 0;
            answer[max_index] = i + 1;
        }
        
        return answer;
    }
}

// class Solution {
//     public int[] solution(int[] emergency) {
//         int[] answer = new int[emergency.length];

//         for (int i = 0; i < emergency.length; i++) {
//             answer[i] = 1;

//             for (int j = 0; j < emergency.length; j++) {
//                 if (emergency[i] < emergency[j]) {
//                     answer[i]++;
//                 }
//             }
//         }

//         return answer;
//     }
// }