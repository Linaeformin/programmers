class Solution {
    public int[][] solution(int n) {
        int[][] answer = new int[n][n];

        // 오른쪽 → 아래 → 왼쪽 → 위
        int[] rowChanges = {0, 1, 0, -1};
        int[] colChanges = {1, 0, -1, 0};

        int row = 0;
        int col = 0;
        int direction = 0;

        for (int number = 1; number <= n * n; number++) {
            answer[row][col] = number;

            if (number == n * n) {
                break;
            }

            int nextRow = row + rowChanges[direction];
            int nextCol = col + colChanges[direction];

            if (!canStraight(answer, nextRow, nextCol)) {
                direction = (direction + 1) % 4;
                nextRow = row + rowChanges[direction];
                nextCol = col + colChanges[direction];
            }

            row = nextRow;
            col = nextCol;
        }

        return answer;
    }

    private boolean canStraight(int[][] answer, int row, int col) {
        int n = answer.length;

        return row >= 0 && row < n
                && col >= 0 && col < n
                && answer[row][col] == 0;
    }
}