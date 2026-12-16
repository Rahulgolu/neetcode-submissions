class Solution {
    public boolean isAnagram(String s, String t) {
        int slen= s.length();
        int tlen= t.length();
        Map<Character,Integer> map = new HashMap<>();

        if(slen != tlen){
            return false;
        }

        for(int i=0; i< slen; i++){
            char c1= s.charAt(i);
            int freq= map.getOrDefault(c1,0);
            map.put(c1,freq+1);
        }

        for(int i=0; i< tlen; i++){
            char c2= t.charAt(i);
            if(!map.containsKey(c2)){
                return false;
            }
            int freq= map.get(c2);
            if(freq == 0){
                return false;
            }

            map.put(c2,freq-1);
        }
        return true;
    }
}
