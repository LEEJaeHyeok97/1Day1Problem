class Solution {
    static int[][] price = {
        {1, 1, 1},
        {5, 1, 1},
        {25, 5, 1}
    };
    static int ans = Integer.MAX_VALUE;
    static int[] arr;
    public int solution(int[] picks, String[] minerals) {
        // 광석 이름 숫자 매핑
        arr = new int[minerals.length];
        int idx = 0;
        for(String mineral : minerals) {
            if(mineral.equals("diamond")) arr[idx] = 0;
            else if(mineral.equals("iron")) arr[idx] = 1;
            else arr[idx] = 2;
            idx++;
        }
        
        backtracking(picks, 0, 0); // 남은 곡괭이 정보 배열, 시작 인덱스, 곡괭이 종류
        
        return ans;
    }
    
    static void backtracking(int[] picks, int offset, int tmp) {
        if(offset >= arr.length || picks[0] + picks[1] + picks[2] == 0) {
            ans = Math.min(ans, tmp);
            return;
        }
        
        for(int i = 0; i < 3; i++) {
            if(picks[i] == 0) continue;
            
            picks[i]--;
            backtracking(picks, offset + 5, tmp + calc(i, offset));
            picks[i]++;
        }
    }
    
    static int calc(int toolIdx, int offset) {
        int tmp = 0;
        for(int i = offset; i < offset + 5; i++) {
            if(i >= arr.length) break;
            tmp += price[toolIdx][arr[i]];
        }
        
        return tmp;
    }
}