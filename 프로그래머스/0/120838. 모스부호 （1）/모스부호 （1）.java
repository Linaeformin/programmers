import java.util.Arrays;

class Solution {
    public String solution(String letter) {
        
        StringBuilder answer = new StringBuilder();
        String[] morse = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        
        String[] let = letter.split(" ");
        
        for (int i = 0; i < let.length; i++){
            for (int j = 0; j < morse.length; j++){
                if (let[i].equals(morse[j])) {
                    answer.append((char) (j + 97));
                    break;
                }
            }
        }

        return answer.toString();
    }
}