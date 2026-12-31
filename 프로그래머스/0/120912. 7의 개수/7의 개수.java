class Solution {
    public int solution(int[] array) {
        int answer = 0;
        for (int a : array) {
            String num = String.valueOf(a);
            for (int i = 0; i < num.length(); i++) {
                if (num.charAt(i) == '7') answer++; 
            }
        }
        return answer;
    }
}
