import java.util.ArrayList;

class Solution {
    public int[] solution(int[] arr, int[] delete_list) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int num : arr) {
            list.add(num);
        }
        
        int count = 0;
        for (int a : arr){
            for (int d : delete_list){
                if (a == d) {
                    list.remove(list.indexOf(a));
                    break;
                }
            }
        }

        return list.stream().mapToInt(num -> num).toArray();
    }
}