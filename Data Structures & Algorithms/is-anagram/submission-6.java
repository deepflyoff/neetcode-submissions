class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> s_hm = new HashMap<>();
        HashMap<Character, Integer> t_hm = new HashMap<>();
        for (int i = 0; i < s.length(); i++){
            s_hm.put(s.charAt(i), s_hm.getOrDefault(s.charAt(i), 0) + 1);
            t_hm.put(t.charAt(i), t_hm.getOrDefault(t.charAt(i), 0) + 1);
        }
        return s_hm.equals(t_hm);
    }
}
