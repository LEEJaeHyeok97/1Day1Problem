// n행 m열 
class Solution {
    static int n, m;
    
    static int[] dx = {0, 0, -1, 1};
    static int[] dy = {-1, 1, 0, 0};
    static char[][] snapshot;
    static char[][] arr;
    static boolean[][] visited;
    public int solution(String[] storage, String[] requests) {
        n = storage.length;
        m = storage[0].length();
        arr = new char[n + 2][m + 2];
        // storage 외부에 한 겹을 더 만든다.
        for(int i = 0; i < n; i++) {
            char[] tmp = storage[i].toCharArray();
            for(int j = 0; j < m; j++) {
                arr[i+1][j+1] = tmp[j];
            }
        }
        
        // storage의 복사본을 만들고
        // dfs 돌면서 해당 requests면 제거
        // requests가 같은 알파벳 2개일 경우 dfs가 아닌 모든 그 알파벳을 완탐으로 제거
        for(String request : requests) {
            char target = request.charAt(0);
            if(request.length() == 1) {
                snapshot = copy();
                visited = new boolean[n + 2][m + 2];
                dfs(target, 0, 0);
            } else {
                removeAll(target);
            }
        }
        return count();
    }
    
    static void dfs(char target, int x, int y) {
        visited[x][y] = true;
        
        if (snapshot[x][y] != '\0') {
            if (snapshot[x][y] == target) arr[x][y] = '\0';
            return;
        }
        
        for(int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];
            if(canGo(nx, ny)) {
                dfs(target, nx, ny);
            }
        }
    }
    
    static boolean canGo(int x, int y) {
        if((0 <= x && x < n + 2) && (0 <= y && y < m + 2)) {
            if(!visited[x][y]) {
                return true;
            }
        }
        
        return false;
    }
    
    static void removeAll(char target) {
        
        for(int i = 0; i < n + 2; i++) {
            for(int j = 0; j < m + 2; j++) {
                if(arr[i][j] == target) arr[i][j] = '\0';
            }
        }
    }
    
    static char[][] copy() {
        char[][] tmp = new char[n+2][m+2];
        
        for(int i = 0; i < n + 2; i++) {
            for(int j = 0; j < m + 2; j++) {
                tmp[i][j] = arr[i][j];
            }
        }
        
        return tmp;
    }
    
    static int count() {
        int cnt = 0;
        for (int i = 0; i < n + 2; i++) {
            for (int j = 0; j < m + 2; j++) {
                if (arr[i][j] != '\0') cnt++;
            }
        }
        return cnt;
    }
}