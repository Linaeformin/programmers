// import java.util.ArrayList;
// import java.util.Arrays;

// class Solution {
//     public int[] solution(String my_string) {

//         ArrayList<Integer> list = new ArrayList<>();
//         for (int i = 0; i < my_string.length(); i++){
//             int num = my_string.charAt(i) - '0';
//             if (num < 10) list.add(num);
//         }
        
//         int answer[] = new int[list.size()];
//         for (int i = 0; i < answer.length; i++){
//             answer[i] = list.get(i);
//         }
        
//         Arrays.sort(answer);
//         return answer;
//     }
// }

import java.util.Arrays;

class Solution {
    public int[] solution(String my_string) {
        String str = my_string.replaceAll("[a-z]", "");
        int[] answer = new int[str.length()];

        for (int i = 0; i < str.length(); i++) {
            answer[i] = str.charAt(i) - '0';
        }

        Arrays.sort(answer);
        return answer;
    }
}