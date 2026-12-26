// t초 동안 붕대 감으면서 1초마다 x만큼 체력 회복
// t초 연속 붕대 성공 시 y만큼 체력 추가 회복
// 최대 체력보다 커지는 것은 불가능
// 공격 당하면 기술 취소. 기술이 취소되거나 끝나면 즉시 붕대 감기 시전, 연속 성공 시간 0 초기화
// 모든 공격이 끝난 직후 남은 체력을 반환
class Solution {
    
    static int[][] attacks;
    public int solution(int[] bandage, int health, int[][] attacks) {
        this.attacks = attacks;
        int answer = -1;
        int lastTime = attacks[attacks.length-1][0];
        int[] time = new int[lastTime + 1]; // 0: 공격X, 1: 공격O
        for(int[] attack : attacks) {
            time[attack[0]] = 1;
        }
        
        // 시간을 순회하면서 현재 체력을 계산, 연속 회복 시간 기록.
        // 현재 체력: curHealth
        int seqHeal = 0;
        int curHealth = health;
        for(int t = 0; t <= lastTime; t++) {
            // 공격 받을 시 체력깎고 연속 성공기록 초기화, 다음 턴부터 회복 시작
            if(time[t] == 1) {
                // 공격 받았을 때. 회복 안함
                seqHeal = 0;
                curHealth -= findDamage(t);
                
                if(curHealth <= 0) {
                    // 죽음
                    return -1;
                }
            } else {
                // 공격 안받았을 때. 회복 함
                seqHeal++;
                curHealth += bandage[1];
                
                if(seqHeal == bandage[0]) {
                    // 시전 시간 충족할 경우 추가 회복
                    curHealth += bandage[2];
                    seqHeal = 0;
                }
                
                // 현재 체력은 최대 체력을 넘을 수 없다.
                if(curHealth > health) curHealth = health;
            }
        }
        
        answer = curHealth <= 0 ? -1 : curHealth;
        
        return answer;
    }
    
    static int findDamage(int t) {
        for(int i = 0; i < attacks.length; i++) {
            if(t == attacks[i][0]) {
                return attacks[i][1];
            }
        }
        
        return -1;
    }
}