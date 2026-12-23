import java.util.ArrayList;

class Solution {
    public int[] solution(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        
        int num = 2;
        
        while (num <= n){
            if (n % num == 0){
                if (!list.contains(num)) list.add(num);
                n /= num;
                continue;
            }
            num++;
        }
        
        return list.stream().mapToInt(a -> a).toArray();
    }
}