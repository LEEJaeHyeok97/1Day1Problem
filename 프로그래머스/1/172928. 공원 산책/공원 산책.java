class Solution {
    static int n, m;
    
    static int[] dx = {0, 0, -1, 1};
    static int[] dy = {-1, 1, 0, 0}; // W, E, N, S
    static int[][] grid;
    public int[] solution(String[] park, String[] routes) {
        n = park.length;
        m = park[0].length();
        
        int curX = 0;
        int curY = 0;
        // draw park
        grid = new int[n][m];
        for(int i = 0; i < n; i++) {
            String str = park[i];
            char[] tmp = str.toCharArray();
            for(int j = 0; j < m; j++) {
                if(tmp[j] == 'S') {
                    curX = i;
                    curY = j;
                    grid[i][j] = 1;
                }
                else if(tmp[j] == 'O') {
                    grid[i][j] = 1;
                } else {
                    grid[i][j] = 0;
                }
            }
        }
        
        // 이동
        for(String route : routes) {
            String[] parsed = route.split(" ");
            String dir = parsed[0];
            Integer dist = Integer.parseInt(parsed[1]);
            
            if(dir.equals("E")) {
                int tx = curX;
                int ty = curY;
                for(int i = 0; i < dist; i++) {
                    int nx = curX + dx[1];
                    int ny = curY + dy[1];
                    
                    if(canGo(nx, ny)) {
                        curX = nx;
                        curY = ny;
                    } else {
                        curX = tx;
                        curY = ty;
                        break;
                    }
                }
            }
            else if(dir.equals("W")) {
                int tx = curX;
                int ty = curY;
                for(int i = 0; i < dist; i++) {
                    int nx = curX + dx[0];
                    int ny = curY + dy[0];
                    
                    if(canGo(nx, ny)) {
                        curX = nx;
                        curY = ny;
                    } else {
                        curX = tx;
                        curY = ty;
                        break;
                    }
                }
            }
            else if(dir.equals("N")) {
                int tx = curX;
                int ty = curY;
                for(int i = 0; i < dist; i++) {
                    int nx = curX + dx[2];
                    int ny = curY + dy[2];
                    
                    if(canGo(nx, ny)) {
                        curX = nx;
                        curY = ny;
                    } else {
                        curX = tx;
                        curY = ty;
                        break;
                    }
                }
            }
            else if(dir.equals("S")) {
                int tx = curX;
                int ty = curY;
                for(int i = 0; i < dist; i++) {
                    int nx = curX + dx[3];
                    int ny = curY + dy[3];
                    
                    if(canGo(nx, ny)) {
                        curX = nx;
                        curY = ny;
                    } else {
                        curX = tx;
                        curY = ty;
                        break;
                    }
                }
            }
        }
        int[] answer = {curX, curY};
        // answer = {curX, curY};
        return answer;
    }
    
    static boolean canGo(int x, int y) {
        if(inRange(x, y) && grid[x][y] != 0) return true;
        return false;
    }
    
    static boolean inRange(int x, int y) {
        return ((0 <= x && x < n) && (0 <= y && y < m));
    }
}