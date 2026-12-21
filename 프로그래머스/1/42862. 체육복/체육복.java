import java.util.*;
// 체육복을 적절히 빌려 최대한 많은 학생이 체육수업을 들어야 한다.
class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        int answer = 0;
        int[] resStock = new int[n];
        for(int i = 0; i < resStock.length; i++) {
            resStock[i] = 1;
        }
        for(int res : reserve) {
            resStock[res-1]++;
        }
        for(int lo : lost) {
            resStock[lo-1]--;
        }
        
        Arrays.sort(lost);
        for(int lo : lost) {
            lo--;
            if(resStock[lo] >= 1) continue;
            if(lo >= 1 && resStock[lo - 1] > 1) {
                resStock[lo-1]--;
                resStock[lo]++;
            } else if(lo+1 < n && resStock[lo + 1] > 1) {
                resStock[lo+1]--;
                resStock[lo]++;
            }
        }
        
        for(int i = 0; i < resStock.length; i++) {
            if(resStock[i] >= 1) answer++;
        }
        
        return answer;
    }
}