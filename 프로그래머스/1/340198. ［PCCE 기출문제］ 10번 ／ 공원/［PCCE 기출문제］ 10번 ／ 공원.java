class Solution {
    static int n, m;
    static String[][] park;
    public int solution(int[] mats, String[][] park) {
        this.park = park;
        int answer = -1;
        n = park.length;
        m = park[0].length;
        for(int mat : mats) {
            for(int i = 0; i <= n - mat; i++) {
                for(int j = 0; j <= m - mat; j++) {
                    if(validate(i, j, mat)) {
                        answer = Math.max(answer, mat);
                    }
                }
            }
        }
        return answer;
    }
    
    static boolean validate(int x, int y, int mat) {
        for(int i = x; i < x + mat; i++) {
            boolean flag = false;
            for(int j = y; j < y + mat; j++) {
                if(!park[i][j].equals("-1")) {
                    flag = true;
                    break;
                }
            }
            if(flag) {
                return false;
            }
        }
        
        return true;
    }
}