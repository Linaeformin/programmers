class Solution {
    public int solution(String[] strArr) {
        int answer = 0;
        int[] array = new int[30];
        for (int i = 0; i < strArr.length; i++){
            array[strArr[i].length() - 1]++;
        }
        for (int a : array){
            if (a > answer) answer = a;
        }
        return answer;
    }
}