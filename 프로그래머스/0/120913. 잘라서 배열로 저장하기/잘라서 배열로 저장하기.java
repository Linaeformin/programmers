class Solution {
    public String[] solution(String my_str, int n) {
        int size = (my_str.length() % n == 0) ? my_str.length() / n : my_str.length() / n + 1;
        
        String[] answer = new String[size];
        
        for (int i = 0; i < size ; i++){
            if (i * n + n >= my_str.length()) 
                answer[i] = my_str.substring(i * n, my_str.length());
            else answer[i] = my_str.substring(i * n, i * n + n);
        }
        
        return answer;
    }
}

// class Solution {
//     public String[] solution(String my_str, int n) {
//         int length = my_str.length();
//         int size = (length + n - 1) / n;
//         String[] answer = new String[size];

//         for (int i = 0; i < size; i++) {
//             answer[i] = my_str.substring(
//                 i * n, Math.min((i + 1) * n, length)
//             );
//         }

//         return answer;
//     }
// }