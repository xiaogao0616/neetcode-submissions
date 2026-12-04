class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<List<String>>();
        List<Map> maps = new ArrayList<Map>();
        for (int i = 0; i < strs.length; i++){
            HashMap<Character, Integer> map = new HashMap<> ();
            for (int j = 0; j < strs[i].length(); j++){
                char target = strs[i].charAt(j);
                map.put(target, map.getOrDefault(target, 0) + 1);
            }
            boolean ifExist = false;
            for (int j = 0; j < maps.size(); j++){
                if (maps.get(j).equals(map)){
                    ans.get(j).add(strs[i]);
                    ifExist = true;
                }
            }
            if(!ifExist){
                maps.add(map);
                List<String> list = new ArrayList<>();
                list.add(strs[i]);
                ans.add(list);
            }
        }
        return ans;
    }
}
