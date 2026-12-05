class Solution {
    public String[] solution(String[] picture, int k) {
        String[] answer = new String[picture.length * k];
        int index = 0;
        for (int i = 0; i < picture.length; i++){
            
            StringBuilder a = new StringBuilder();
            for (int j = 0; j < picture[i].length(); j++){
                a.append(String.valueOf(picture[i].charAt(j)).repeat(k));
            }
            
            for (int r = 0; r < k; r++){
                answer[index++] = a.toString();
            }
        }
        return answer;
    }
}