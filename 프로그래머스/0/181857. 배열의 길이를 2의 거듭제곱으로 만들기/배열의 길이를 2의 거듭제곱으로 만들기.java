class Solution {
    public int[] solution(int[] arr) {
        int length = 1;
        while (length < arr.length) {
            length *= 2;
        }

        int[] answer = new int[length];
        for (int j = 0; j < arr.length; j++) {
            answer[j] = arr[j];
        }

        return answer;
    }
}