class Solution {
    public String solution(String n_str) {
        StringBuilder answer = new StringBuilder();
        int start = 0;
        
        for (int i = 1; i < n_str.length() + 1; i++){
            if (n_str.charAt(i - 1)=='0') start = i;
            else break;
        }

        for (int i = start; i < n_str.length(); i++){
            answer.append(n_str.charAt(i));
        }

        return answer.toString();
    }
}