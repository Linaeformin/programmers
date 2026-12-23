class Solution {
    public int solution(String s) {
        int answer = 0;
        String[] array = s.split(" ");
        for (int i = 0; i < array.length; i++){
            if (!array[i].equals("Z")){
                answer += Integer.parseInt(array[i]);
            } else {
                answer -= Integer.parseInt(array[i - 1]);  
            }
            
        }
        return answer;
    }
}

// import java.util.Stack;

// class Solution {
//     public int solution(String s) {
//         int answer = 0;
//         Stack<Integer> stack = new Stack<>();

//         for (String str : s.split(" ")) {
//             if (str.equals("Z")) {
//                 stack.pop();
//             } else {
//                 stack.push(Integer.parseInt(str));
//             }
//         }

//         for (int num : stack) {
//             answer += num;
//         }

//         return answer;
//     }
// }