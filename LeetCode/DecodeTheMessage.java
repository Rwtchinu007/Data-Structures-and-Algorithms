class Solution {
    public String decodeMessage(String key, String message) {
        Map<Character,Character> map = new HashMap<>();
        char mes = 'a';
        for(char ch:key.toCharArray()){
            if(map.containsKey(ch)) continue;
            else if(ch==' ') continue;
            else {
                map.put(ch,mes);
                mes++;
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch:message.toCharArray()){
            if(ch==' ') sb.append(" ");
            else if(map.containsKey(ch)){
            sb.append(map.get(ch));
            }
        }
        return sb.toString();
    }
}