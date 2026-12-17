// 유연근무제
// 토,일 출근 시각은 이벤트에 영향x
// 상품을 받을 직원이 몇 명인지
class Solution {
    static int[] day = {1, 1, 1, 1, 1, 0, 0}; // 월~일
    public int solution(int[] schedules, int[][] timelogs, int startday) {
        int answer = 0;
        int startDay = (startday + 7 - 1) % 7;
        for(int i = 0; i < schedules.length; i++) {
            int schedule = schedules[i];
            int scheduleMin = calculateMin(schedule);
            
            int curDay = startDay;
            boolean flag = false;
            for(int time : timelogs[i]) {
                if(day[curDay] == 0) {
                    curDay = (curDay + 1) % 7;
                    continue;
                }
                int min = calculateMin(time);
                
                if(min > scheduleMin + 10) {
                    flag = true;
                    break;
                }
                
                curDay = (curDay + 1) % 7;
            }
            
            if(!flag) answer++;
        }
        
        return answer;
    }
    
    static int calculateMin(int t) {
        int h = t / 100;
        int m = t % 100;
        
        return (h * 60) + m;
    }
}