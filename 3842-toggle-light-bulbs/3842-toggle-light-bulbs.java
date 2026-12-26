
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of each bulb
        for (int i = 0; i < bulbs.size(); i++) {
            map.put(bulbs.get(i),
                map.getOrDefault(bulbs.get(i), 0) + 1);
        }

        List<Integer> list = new ArrayList<>();

        // Add bulbs having odd frequency
        for (int key : map.keySet()) {
            if (map.get(key) % 2 != 0) {
                list.add(key);
            }
        }

        Collections.sort(list);

        return list;
    }
}
