class Solution {
    public int solution(int num, int k) {
        String number = String.valueOf(num);

        for (int i = 0; i < number.length(); i++){
            if (number.charAt(i) == k + '0') return i + 1;
        }
        return -1;
    }
}

// class Solution {
//     public int solution(int num, int k) {
//         int index = String.valueOf(num).indexOf(k + '0');
//         return index == -1 ? -1 : index + 1;
//     }
// }

// class Solution {
//     public int solution(int num, int k) {
//         return ("-" + num).indexOf(String.valueOf(k));
//     }
// }
