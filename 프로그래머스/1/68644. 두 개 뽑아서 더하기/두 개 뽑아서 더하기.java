import java.util.TreeSet;

class Solution {
    public int[] solution(int[] numbers) {

        TreeSet<Integer> set = new TreeSet<>();
        
        // 1. TreeSet에 저장
        for (int i = 0; i < numbers.length; i++){
            for (int j = i + 1; j < numbers.length; j++){
                if (i == j) continue;
                set.add(numbers[i] + numbers[j]);
            }
        }
        
        // 2. 배열로 변환
        int[] answer = new int[set.size()];
        int count = 0;
        
        for (int n : set) {
            answer[count] = n;
            count++;
        }

        // return answer;
        return set.stream().sorted().mapToInt(n -> n).toArray();
        // mapToInt(Integer::intValue)와 동일
    }
}