import java.util.ArrayList;
import java.util.Arrays;

// class Solution {
//     public int[] solution(int n, int[] numlist) {
//         ArrayList<Integer> list = new ArrayList<>();
//         for (int num : numlist) {
//             if (num % n == 0) list.add(num); 
//         }
//         return list.stream().mapToInt(a -> a).toArray();
//     }
// }

class Solution {
    public int[] solution(int n, int[] numlist) {
        return Arrays.stream(numlist).filter(a -> a % n == 0).toArray();
    }
}