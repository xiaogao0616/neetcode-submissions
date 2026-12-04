class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for (int i = 0; i < strs.length; i++){
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            if (!groups.containsKey(key)){
                groups.put(key, new ArrayList<String> ());
            }
            groups.get(key).add(strs[i]);
        }
        return new ArrayList(groups.values());
    }
}
