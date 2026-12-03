class Solution {
    public String solution(String[] str_list, String ex) {
        StringBuilder answer = new StringBuilder();
        for (String str : str_list){
            if (str.contains(ex)){
                int first = str.indexOf(ex);
                int last = first + ex.length();
                for (int i = 0; i < str.length(); i++){
                    if (i < first && i > last) answer.append(str.charAt(i));
                }
                continue;
            }
            answer.append(str);
        }
        return answer.toString();
    }
}