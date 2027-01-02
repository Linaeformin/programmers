class Solution {
    public int solution(int[][] board) {
        int answer = 0;
        int[][] b = new int[board.length][board[0].length];

        // 1. 지뢰 찾기
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 1) {
                    markDanger(b, i, j);
                }
            }
        }

        // 3. 안전지역 개수 세기
        for (int i = 0; i < b.length; i++){
            for (int j = 0; j < b[0].length; j++){
                if (b[i][j] == 0) answer++;
            }
        }

        return answer;
    }

    // 2. 지뢰 주변을 위험지역으로 표시
    private void markDanger(int[][] b, int i, int j) {
        for (int n = -1; n <= 1; n++) {
            for (int m = -1; m <= 1; m++) {
                int row = i + n;
                int col = j + m;

                if (row >= 0 && row < b.length && col >= 0 && col < b[0].length) {
                    b[row][col] = 1;
                }
            }
        }
    }
}