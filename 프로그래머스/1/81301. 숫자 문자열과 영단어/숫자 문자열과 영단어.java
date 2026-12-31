class Solution {
    public int solution(String s) {
        StringBuilder answer = new StringBuilder();
        StringBuilder a = new StringBuilder();
        for (int i = 0; i < s.length(); i++){
            switch (s.charAt(i)) {
                case '0' : answer.append('0'); break;
                case '1' : answer.append('1'); break;
                case '2' : answer.append('2'); break;
                case '3' : answer.append('3'); break;
                case '4' : answer.append('4'); break;
                case '5' : answer.append('5'); break;
                case '6' : answer.append('6'); break;
                case '7' : answer.append('7'); break;
                case '8' : answer.append('8'); break;
                case '9' : answer.append('9'); break;
                default: a.append(s.charAt(i));
                    switch (a.toString()){
                        case "zero" : answer.append('0'); a.setLength(0); break;
                        case "one" : answer.append('1'); a.setLength(0); break;
                        case "two" : answer.append('2'); a.setLength(0); break;
                        case "three" : answer.append('3'); a.setLength(0); break;
                        case "four" : answer.append('4'); a.setLength(0); break;
                        case "five" : answer.append('5'); a.setLength(0); break;
                        case "six" : answer.append('6'); a.setLength(0); break;
                        case "seven" : answer.append('7'); a.setLength(0); break;
                        case "eight" : answer.append('8'); a.setLength(0); break;
                        case "nine" : answer.append('9'); a.setLength(0); break;
                    }
            }
        }
        return Integer.parseInt(answer.toString());
    }
}
