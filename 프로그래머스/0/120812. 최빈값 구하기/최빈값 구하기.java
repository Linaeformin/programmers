import java.util.HashMap;

class Solution {
    public int solution(int[] array) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int arr : array) {
            map.put(arr, map.getOrDefault(arr, 0) + 1);
        }
        
        int max_count = 0;
        int answer = -1;
        
        for (int m : map.keySet()){
            if (map.get(m) > max_count) {
                answer = m;
                max_count = map.get(m);
            } else if (map.get(m) == max_count) {
                answer = -1;
            }
        }

        return answer;
    }
}