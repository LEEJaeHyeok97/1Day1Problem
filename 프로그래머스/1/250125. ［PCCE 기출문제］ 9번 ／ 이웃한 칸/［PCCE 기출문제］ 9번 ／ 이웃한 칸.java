// 한 칸을 골랐을 때, 위아래왼오 중 같은 색깔로 칠해진 칸의 개수
class Solution {
    static int n, m;
    
    static int[] dx = {0, 0, -1, 1};
    static int[] dy = {-1, 1, 0, 0};
    public int solution(String[][] board, int h, int w) {
        int answer = 0;
        n = board.length;
        m = board[0].length;
        for(int i = 0; i < 4; i++) {
            int nx = h + dx[i];
            int ny = w + dy[i];
            
            if(inRange(nx, ny) && board[nx][ny].equals(board[h][w])) {
                answer++;
            }
        }
        
        return answer;
    }
    
    static boolean inRange(int x, int y) {
        return ((0 <= x && x < n) && (0 <= y && y < m));
    }
}