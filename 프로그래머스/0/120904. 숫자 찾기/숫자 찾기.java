class Solution {
    public int solution(int num, int k) {
        int answer = 0;
        String number = String.valueOf(num);

        for (int i = 0; i < number.length(); i++){
            if (number.charAt(i) == k + '0') return i + 1;
        }
        return -1;
    }
}