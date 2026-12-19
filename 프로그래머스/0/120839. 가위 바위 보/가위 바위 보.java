class Solution {
    public String solution(String rsp) {
        StringBuilder answer = new StringBuilder();
        
        for (int i = 0; i < rsp.length(); i++){
            switch (rsp.charAt(i)){
                case '0' -> answer.append(5);
                case '2' -> answer.append(0);
                case '5' -> answer.append(2);
            }
        }
        
        return answer.toString();
    }
}