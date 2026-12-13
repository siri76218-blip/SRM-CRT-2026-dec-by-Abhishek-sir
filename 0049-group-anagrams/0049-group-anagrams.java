class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, ArrayList<String>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();

        for(String s : strs) {

            char[] ch = s.toCharArray();
            Arrays.sort(ch);

            String key = new String(ch);

            if(!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key).add(s);
        }

        for(String key : map.keySet()) {
            result.add(map.get(key));
        }

        return result;
    }
}