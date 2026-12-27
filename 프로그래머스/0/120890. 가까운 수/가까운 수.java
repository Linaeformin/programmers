class Solution {
    public int solution(int[] array, int n) {
        // sort 해봤는데 시간이 오래 걸림.
        int min = array[0];
        for (int i = 0; i < array.length; i++){
            if (Math.abs(array[i] - n) < Math.abs(min - n)) 
                min = array[i];
            else if (Math.abs(array[i] - n) == Math.abs(min - n)) 
                min = Math.min(array[i], min);
        }
        return min;
    }
}