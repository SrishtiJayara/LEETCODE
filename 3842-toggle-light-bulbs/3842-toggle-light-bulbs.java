class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);

            if (ans.contains(num)) {
                ans.remove(Integer.valueOf(num));
            } else {
                ans.add(num);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}
