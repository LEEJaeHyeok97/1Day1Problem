import java.util.*;

// 종류가 같은 파이프를 한꺼번에 모두 열었다가 닫을 수 있다.
// 한 종류의 파이프를 연 후 다시 닫기 전에 다른 종류의 파이프를 열 수 없다.
// k번 파이프를 여닫아 최대한 많은 배양체에 바이러스를 감염
// 감염된 배양체 개수 최대값 반환
class Solution {
    static int n, k;
    static int answer = 0;
    
    static List<Integer>[][] graph;
    public int solution(int n, int infection, int[][] edges, int k) {
        this.n = n;
        this.k = k;
        
        // 감염 목록 배열, 연결 관계 표현하는 인접 List
        graph = new ArrayList[4][n + 1];
        for(int type = 1; type <= 3; type++) {
            for(int node = 1; node <= n; node++) {
                graph[type][node] = new ArrayList<>();
            }
        }
        for(int[] edge : edges) {
            graph[edge[2]][edge[0]].add(edge[1]);
            graph[edge[2]][edge[1]].add(edge[0]);
        }
        
        // 2. 시작 노드 감염 처리
        boolean[] infected = new boolean[n+1];
        infected[infection] = true;
        
        // 3. 파이프를 여는 모든 순서 탐색
        dfs(0, 0, infected);
        return answer;
    }
    
    static void dfs(int opened, int prevType, boolean[] infected) {
        answer = Math.max(answer, count(infected));
        if(opened == k) {
            return;
        }
        
        for(int type = 1; type <= 3; type++) {
            if(type == prevType) {
                continue;
            }
            
            dfs(opened + 1, type, spread(type, infected));
        }
    }
    
    //type 파이프를 열었을 때의 감염 상태를 새 배열로 반환
    static boolean[] spread(int type, boolean[] infected) {
        boolean[] next = infected.clone();
        LinkedList<Integer> queue = new LinkedList<>();
        for(int node = 1; node <= n; node++) {
            if(next[node]) {
                queue.add(node);
            }
        }
        
        while(!queue.isEmpty()) {
            int current = queue.poll();
            for(int neighbor : graph[type][current]) {
                if(!next[neighbor]) {
                    next[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        
        return next;
    }
    
    static int count(boolean[] infected) {
        int count = 0;
        for (boolean value : infected) {
            if (value) {
                count++;
            }
        }
        return count;
    }
}