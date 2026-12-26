class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> l = new ArrayList<>();
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i = 0;i < bulbs.size();i++){
            mp.put(bulbs.get(i), mp.getOrDefault(bulbs.get(i), 0) + 1);
            if(mp.get(bulbs.get(i)) % 2 == 0) l.remove(bulbs.get(i));
            else l.add(bulbs.get(i));
        }
        Collections.sort(l);
        return l;
    }
}