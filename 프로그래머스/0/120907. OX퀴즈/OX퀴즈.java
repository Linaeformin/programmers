import java.util.Arrays;

class Solution {
    public String[] solution(String[] quiz) {
        String[] answer = new String[quiz.length];

        for (int i = 0; i < answer.length; i++){
            String[] q = quiz[i].split(" ");
            int result = Integer.parseInt(q[0]);

            for (int j = 1; j < q.length; j += 2){
                if (q[j].equals("+")){
                    result += Integer.parseInt(q[j + 1]);
                } else if (q[j].equals("-")) {
                    result -= Integer.parseInt(q[j + 1]);
                } else {
                    answer[i] = (result == Integer.parseInt(q[j + 1])) ? "O" : "X";
                }
            }
        }
        
        return answer;
    }
}