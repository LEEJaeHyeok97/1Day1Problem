class Solution {
    public boolean isAnagram(String s, String t) {
        // s의 문자별 갯수를 map에 담는다.
        HashMap<Character, Integer> sMap = new HashMap<>();
        for(Character c : s.toCharArray()) {
            sMap.put(c, sMap.getOrDefault(c, 0) + 1);
        }

        // t의 문자별 갯수를 map에 담는다.
        HashMap<Character, Integer> tMap = new HashMap<>();
        for(Character c : t.toCharArray()) {
            tMap.put(c, tMap.getOrDefault(c, 0) + 1);
        }

        // s의 문자를 순회하며 문자별 개수가 s와 t의 map의 개수가 일치하는지 확인한다.
        // 하나라도 일치하지 않으면 false를 반환, 그 외 true 반환
        String longer = s.length() >= t.length() ? s : t; 
        for(Character c : longer.toCharArray()) {
            int v1 = sMap.getOrDefault(c,0);
            int v2 = tMap.getOrDefault(c, 0);

            System.out.println(v1 + " " + v2);
            if(v1 != v2) {
                System.out.println(v1 + " " + v2);
                return false;
            }
        }

        return true;
    }
}