// import java.util.HashMap;

// class Solution {
//     public int solution(int[] nums) {
//         HashMap<Integer, Integer> map = new HashMap<>();
        
//         for (int n : nums){
//             map.put(n, map.getOrDefault(n, 0) + 1);
//         }
        
//         return Math.min(map.size(), nums.length / 2);
//     }
// }

import java.util.HashSet;

class Solution {
    public int solution(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int n : nums) {
            set.add(n);
        }

        return Math.min(set.size(), nums.length / 2);
    }
}