class Solution {
    public int solution(String my_string) {
        int answer = 0;
        int num = 0;
        
        for (int i = 0; i < my_string.length(); i++){
            if ((int) my_string.charAt(i) < 65) {
                num *= 10;
                num += my_string.charAt(i) - '0';
            } else if (num != 0) {
                answer += num;
                num = 0;
            }
        }

        return answer + num;
    }
}

// class Solution {
//     public int solution(String my_string) {
//         int answer = 0;

//         for (String s : my_string.replaceAll("[a-zA-Z]+", " ").split(" ")) {
//             if (!s.isEmpty()) answer += Integer.parseInt(s);
//         }

//         return answer;
//     }
// }