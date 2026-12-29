// class Solution {
//     public int solution(String[] s1, String[] s2) {
//         int answer = 0;
//         for (String a : s1) {
//             for (String b : s2){
//                 if (a.equals(b)) {
//                     answer++;
//                     break;
//                 }
//             }
//         }
//         return answer;
//     }
// }

import java.util.HashSet;
import java.util.Arrays;

class Solution {
    public int solution(String[] s1, String[] s2) {
        int answer = 0;
        HashSet<String> set = new HashSet<>(Arrays.asList(s1));

        for (String b : s2) {
            if (set.contains(b)) {
                answer++;
            }
        }

        return answer;
    }
}