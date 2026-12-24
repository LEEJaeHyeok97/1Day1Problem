// 
class Solution {
    
    public String solution(String[] cards1, String[] cards2, String[] goal) {
        // String answer = "";
        int card1Idx = 0;
        int card2Idx = 0;
        for(String str : goal) {
            if(card1Idx < cards1.length && cards1[card1Idx].equals(str)) {
                card1Idx++;
            } else if(card2Idx < cards2.length && cards2[card2Idx].equals(str)) {
                card2Idx++;
            } else {
                return "No";
            }
        }
        return "Yes";
    }
}