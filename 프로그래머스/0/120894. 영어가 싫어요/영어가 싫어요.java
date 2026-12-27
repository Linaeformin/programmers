class Solution {
    public long solution(String numbers) {
        long answer = 0;
        StringBuilder number = new StringBuilder();
        number.append(numbers);
        
        while (true) {
            String num = number.toString();
            if (num.startsWith("zero")) {
                answer *= 10;
                number.delete(0, 4);
            }
            else if (num.startsWith("one")) {
                answer *= 10;
                answer += 1;
                number.delete(0, 3);
            }
            else if (num.startsWith("two")) {
                answer *= 10;
                answer += 2;
                number.delete(0, 3);
            }            
            else if (num.startsWith("three")) {
                answer *= 10;
                answer += 3;
                number.delete(0, 5);
            }            
            else if (num.startsWith("four")) {
                answer *= 10;
                answer += 4;
                number.delete(0, 4);
            }            
            else if (num.startsWith("five")) {
                answer *= 10;
                answer += 5;
                number.delete(0, 4);
            }            
            else if (num.startsWith("six")) {
                answer *= 10;
                answer += 6;
                number.delete(0, 3);
            }            
            else if (num.startsWith("seven")) {
                answer *= 10;
                answer += 7;
                number.delete(0, 5);
            }            
            else if (num.startsWith("eight")) {
                answer *= 10;
                answer += 8;
                number.delete(0, 5);
            }            
            else if (num.startsWith("nine")) {
                answer *= 10;
                answer += 9;
                number.delete(0, 4);
            }
            
            if (number.length() == 0) break;
        }
        return answer;
    }
}