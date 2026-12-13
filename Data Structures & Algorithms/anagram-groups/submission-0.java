class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> hashmap = new HashMap();
        for(int i= 0; i< strs.length; i++){
            String currentWord = strs[i];
            char[] chars = currentWord.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            if(hashmap.containsKey(key)){
                //retrieve exsiting key from list and add currentWord
                //to that list
              hashmap.get(key).add(currentWord);
        
            }else{
                // cretae new string list and add
                List<String> list = new ArrayList<>();
                list.add(currentWord);
                hashmap.put(key, list);

            }
        }

        return new ArrayList<>(hashmap.values());
    }
}
