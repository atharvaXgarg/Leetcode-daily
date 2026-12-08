class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character> hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(hm.containsKey(s.charAt(i))){
                if(hm.get(s.charAt(i))!=t.charAt(i)){
                    return false;
                }
            }
            else{
                hm.put(s.charAt(i),t.charAt(i));
            }
        }
        // to find that each key is mapped to unique value
        HashSet<Character> hs=new HashSet<>();
        for(Character values:hm.values()){
            hs.add(values);
        }
        return hs.size()==hm.size();
    }
}
