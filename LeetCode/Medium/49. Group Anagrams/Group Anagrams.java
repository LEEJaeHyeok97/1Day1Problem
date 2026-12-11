class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> arr = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();
        for(String str : strs) {
            char[] cArr = str.toCharArray();
            Arrays.sort(cArr);
            String sortedWord = new String(cArr);
            if(map.get(sortedWord) != null) {
                List<String> li = map.get(sortedWord);
                li.add(str);
                map.put(sortedWord, li);
            } else {
                List<String> li = new ArrayList<>();
                li.add(str);
                map.put(sortedWord, li);
            }
        } 

        for(Map.Entry<String, List<String>> entry : map.entrySet()) {
            arr.add(entry.getValue());
        }

        return arr;
    }
}