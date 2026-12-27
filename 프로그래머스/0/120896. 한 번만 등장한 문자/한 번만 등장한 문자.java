import java.util.TreeMap;

class Solution {
    public String solution(String s) {
        StringBuilder answer = new StringBuilder();
        TreeMap<String, Integer> map = new TreeMap<>();
        for (int i = 0; i < s.length(); i++){
            String str = String.valueOf(s.charAt(i));
            map.put(str, map.getOrDefault(str, 0) + 1);
        }
        for (String n : map.keySet()){
            if (map.get(n) == 1) answer.append(n);
        }
        return answer.toString();
    }
}