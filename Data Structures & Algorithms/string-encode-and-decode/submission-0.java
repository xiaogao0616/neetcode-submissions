class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s: strs){
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while ( i < str.length()){
            int j = str.indexOf('#', i);
            int num = Integer.parseInt(str.substring(i, j));
            int start = j + 1;
            i = start + num;
            res.add(str.substring(start, start + num));
        }
        return res;
    }
}