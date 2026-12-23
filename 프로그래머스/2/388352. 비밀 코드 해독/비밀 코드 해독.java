import java.util.*;

class Solution {
    static int answer = 0;
    static int n;
    
    static int[] ans;
    static int[][] q;
    static ArrayList<Integer> arr = new ArrayList<>();
    static int[] match;
    public int solution(int n, int[][] q, int[] ans) {
        this.ans = ans;
        this.n = n;
        this.q = q;
        
        backtracking(1);
        
        return answer;
    }
    
    static void backtracking(int num) {
        if(arr.size() == 5) {
            if(isCandidate()) answer++;
            return;
        }
        
        for(int i = num; i <= n; i++) {
            arr.add(i);
            backtracking(i + 1);
            arr.remove(arr.size() - 1);
        }
    }
    
    static boolean isCandidate() {
        int[] tmp = new int[q.length];
        for(int i = 0; i < q.length; i++) {
            int cnt = 0;
            for(int v = 0; v < 5; v++) {
                for(int j = 0; j < 5; j++) {
                    if(arr.get(v) == q[i][j]) cnt++;
                }
            }
            
            tmp[i] = cnt;
        }
        
        for(int i = 0; i < q.length; i++) {
            if(tmp[i] != ans[i]) {
                return false;
            }
        }
        
        return true;
    }
}