class Solution {
    public int[] solution(String s) {
        int[] answer = new int[s.length()];
        int[] alpha = new int[26];
        
        // 0) 배열 초기화
        for (int i = 0; i < alpha.length; i++){
            alpha[i] = -1;
        }
        
        for (int i = 0; i < s.length(); i++){
            // 1) 인덱스 구하기 (몇 번째 알파벳인지)
            int index = s.charAt(i) - 'a';
            
            // 2) 차이 구하기 - 처음 삽입
            if (alpha[index] == -1){
                answer[i] = -1;
            } else {
                answer[i] = i - alpha[index];
            }
            
            // 3) 해당 알파벳의 가장 최근에 들어간 index로 갱신
            alpha[index] = i;
        }
        
        return answer;
    }
}