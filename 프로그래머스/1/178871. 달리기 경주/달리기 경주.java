import java.util.*;
// 호명 시 바로 앞 선수를 추월
// 선수들의 이름을 1등부터 순서대로
class Solution {
    public String[] solution(String[] players, String[] callings) {
        // String[] answer = {};
        HashMap<String, Integer> map = new HashMap<>();
        for(int i = 0; i < players.length; i++) {
            map.put(players[i], i);
        }
        
        for(String calling : callings) {
            // 인덱스 찾기
            Integer idx = map.get(calling);
            // 찾은 인덱스로 앞에 player랑 players에서 바꿔주기
            String name = players[idx-1];
            players[idx-1] = players[idx];
            players[idx] = name;
            // players에서 얻은 이름으로 map 인덱스값 업데이트하기
            map.put(name, idx);
            map.put(players[idx-1], idx-1);
        }
        
        return players;
    }
}