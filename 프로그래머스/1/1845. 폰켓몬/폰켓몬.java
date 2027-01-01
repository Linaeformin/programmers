import java.util.HashMap;

class Solution {
    public int solution(int[] nums) {
        int answer = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int n : nums){
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        for (int k : map.keySet()){
            answer++;
            if (answer >= nums.length / 2) break;
        }
        return answer;
    }
}