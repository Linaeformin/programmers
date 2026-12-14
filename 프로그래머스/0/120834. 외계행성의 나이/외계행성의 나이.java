class Solution {
    public String solution(int age) {
        
        int n = 1000;
        StringBuilder sb = new StringBuilder();
        
        while (n >= 1) {
            sb.append((char) (age / n + 97));
            age %= n;
            n /= 10;
        }
        
        String answer = sb.toString();
        answer = answer.replaceFirst("^a+", "");
        return answer;
    }
}