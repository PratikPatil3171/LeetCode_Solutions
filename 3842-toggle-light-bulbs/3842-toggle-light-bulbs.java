class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();

        int[] freq = new int[101];

        for(int i=0; i<n; i++){
            freq[bulbs.get(i)]++;
        }

        ArrayList<Integer> res = new ArrayList<>();

        for(int i=0; i<=100; i++){
            if(freq[i] % 2 != 0){
                res.add(i);
            }
        }

        return res;
    }
}