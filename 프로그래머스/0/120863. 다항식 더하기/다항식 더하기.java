import java.util.Arrays;

class Solution {
    public String solution(String polynomial) {
        StringBuilder answer = new StringBuilder();
        String[] poly = polynomial.split(" ");
        
        // x의 계수, 상수
        int x = 0;
        int y = 0;
        
        for (int i = 0; i < poly.length; i++){
            if (poly[i].contains("x")){
                poly[i] = poly[i].replace("x", "");
                
                if (poly[i].isEmpty()) x++;
                else {
                    x += Integer.parseInt(poly[i]);
                }
            }
            else if (!poly[i].equals("+")) y += Integer.parseInt(poly[i]);
        }

        
        if (x == 1) {
            answer.append("x");
        } else if (x != 0) {
            answer.append(String.valueOf(x) + "x");
        }
        
        if (y != 0) {
            if (x == 0) answer.append(String.valueOf(y));
            else answer.append(" + " + String.valueOf(y));
        }
        
        return answer.toString();
    }
}