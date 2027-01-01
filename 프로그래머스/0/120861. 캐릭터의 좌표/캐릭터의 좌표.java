class Solution {
    public int[] solution(String[] keyinput, int[] board) {
        int[] answer = new int[2];;
        int maxX = board[0] / 2;
        int maxY = board[1] / 2;
        int minX = -1 * maxX;
        int minY = -1 * maxY;
        
        for (String k : keyinput){
            if (k.equals("right") && answer[0] < maxX) answer[0]++;
            else if (k.equals("left") && answer[0] > minX) answer[0]--;
            else if (k.equals("up") && answer[1] < maxY) answer[1]++;
            else if (k.equals("down") && answer[1] > minY) answer[1]--;


        }
        
        return answer;
    }
}
