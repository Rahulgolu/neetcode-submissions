class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for(String word : strs){
        int len = word.length();
        sb.append(len);
        sb.append("#");
        sb.append(word);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<String>();
        int lengths = str.length();
        int index = 0;
        while(index < lengths){
            int delimiter = str.indexOf("#", index);
            String s = str.substring(index, delimiter);
            int len = Integer.parseInt(s);

            int start = delimiter + 1;
            int end = start + len;
            
            String word = str.substring(start,end);
            list.add(word);
            index = end;
        }

        return list;

    }
}
