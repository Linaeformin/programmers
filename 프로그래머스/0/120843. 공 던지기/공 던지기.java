class Solution {
    public int solution(int[] numbers, int k) {
//         // 몇 번 던졌는지 카운트
//         int count = 0;
//         // 현재 인덱스
//         int index = 0;
        
//         while (true) {
//             count++;
            
//             if (count == k) break;
            
//             if (index + 2 > numbers.length - 1){
//                 index = index + 2 - numbers.length;
//             } else {
//                 index += 2;
//             }
//         }
//         return index + 1;
        
        return numbers[((k - 1) * 2) % numbers.length];
    }
}