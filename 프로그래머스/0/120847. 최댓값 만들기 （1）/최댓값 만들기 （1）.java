// import java.util.Arrays;

// class Solution {
//     public int solution(int[] numbers) {
//         Arrays.sort(numbers);
//         return numbers[numbers.length - 1] * numbers[numbers.length - 2];
//     }
// }

class Solution {
    public int solution(int[] numbers) {
        int max = 0;
        int second = 0;

        for (int num : numbers) {
            if (num >= max) {
                second = max;
                max = num;
            } else if (num > second) {
                second = num;
            }
        }

        return max * second;
    }
}