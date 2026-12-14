class Solution {
    public int[] solution(int[] num_list) {
        int[] answer = new int[num_list.length];
        int size = answer.length;
        for (int i = 0; i < size; i++){
            answer[i] = num_list[size - 1 - i];
        }
        return answer;
    }
}