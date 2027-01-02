// class Solution {
//     public int solution(String[] spell, String[] dic) {
//         int num = 0;
//         for (int i = 0; i < dic.length; i++){
//             int count = 0;
//             for (int j = 0; j < spell.length; j++){
//                 if (dic[i].contains(spell[j])) {
//                     count++;
//                 }
//             }

//             if (count >= spell.length) num++;
//         }
        
//         if (num > 0) return 1;
//         else return 2;
//     }
// }

class Solution {
    public int solution(String[] spell, String[] dic) {
        for (String word : dic) {
            int count = 0;

            for (String s : spell) {
                int first = word.indexOf(s);
                int last = word.lastIndexOf(s);

                if (first != -1 && first == last) {
                    count++;
                }
            }

            if (count == spell.length) return 1;
        }

        return 2;
    }
}