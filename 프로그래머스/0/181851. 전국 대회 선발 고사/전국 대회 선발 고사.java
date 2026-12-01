import java.util.Arrays;

class Solution {
    public int solution(int[] rank, boolean[] attendance) {
        int answer = 0;
        
        // 1) 반복문으로 불참한 학생들은 rank.length + 1 값으로 rank를 교체한다
        for (int i = 0; i < rank.length; i++){
            if (!attendance[i]) rank[i] = rank.length + 1;
        }

        // 2) 실제 참가한 학생들의 배열이 앞에 오게 정렬한다.
        int[] copy = Arrays.copyOfRange(rank, 0, rank.length);
        Arrays.sort(copy);
        
        // 3) 상위 세 명을 담을 배열
        int[] selected = new int[3];

        // 4) copy에서 상위 세 명의 등수와 rank를 비교해 학생을 찾는다.
        for (int i = 0; i < selected.length; i++) {
            for (int j = 0; j < rank.length; j++) {
                if (rank[j] == copy[i]) {
                    // 5) 학생의 인덱스 번호를 저장한다.
                    selected[i] = j;
                    break;
                }
            }
        }

        // 결과값 반환
        return 10000 * selected[0] + 100 * selected[1] + selected[2];
    }
}

// class Solution {
//     public int solution(int[] rank, boolean[] attendance) {
//         int answer = 0;
//         int previousRank = 0;

//         for (int count = 0; count < 3; count++) {
//             int bestRank = rank.length + 1;
//             int bestStudent = 0;

//             for (int i = 0; i < rank.length; i++) {
//                 if (attendance[i] && rank[i] > previousRank && rank[i] < bestRank) {
//                     bestRank = rank[i];
//                     bestStudent = i;
//                 }
//             }

//             answer = answer * 100 + bestStudent;
//             previousRank = bestRank;
//         }

//         return answer;
//     }
// }