class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();
        for(int i = 0; i< p.length(); i++){
            char ch = p.charAt(i);
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }
        int i = 0, j = 0;
        while(j < s.length()){
            char ch = s.charAt(j);
            if(map1.containsKey(ch)){
                map2.put(ch, map2.getOrDefault(ch, 0) + 1);
            }
            else{
                map2.clear();
                i = j + 1;
            }
            if(j - i +1 == p.length()){
                if(map1.equals(map2)){
                    list.add(i);
                }
                char leftCh = s.charAt(i);
                map2.put(leftCh, map2.get(leftCh) - 1);
                if(map2.get(leftCh) == 0) map2.remove(leftCh);
                i++;
            }
            j++;
        }
        return list;
    }
}//potd