class Solution {
    public int solution(int hp) {
        int answer = 0;
        answer += hp / 5;
        answer += (hp - (hp / 5 * 5)) / 3;
        answer += (hp - (hp / 5 * 5)) % 3;
        return answer;
    }
}