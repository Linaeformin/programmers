import java.util.ArrayList;

class Solution {
    public int[] solution(int[] arr, int[] delete_list) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int num : arr) {
            list.add(num);
        }
        
        for (int d : delete_list){
            list.remove(Integer.valueOf(d));
        }

        return list.stream().mapToInt(num -> num).toArray();
    }
}