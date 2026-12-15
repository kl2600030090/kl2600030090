class Solution {
    public int totalFruit(int[] fruits) {
        HashMap <Integer, Integer> map = new HashMap<>();
        int n = fruits.length;
        int left  =0;
        int max_picked = 0;
        for(int right  = 0;right<n;right++){
            int current_fruit = fruits[right];
            map.put(current_fruit,map.getOrDefault(current_fruit,0) + 1);
            while(map.size() > 2){
                int fruitAtLeft = fruits[left];
                map.put(fruitAtLeft,map.get(fruitAtLeft) -1);
                if(map.get(fruitAtLeft) == 0){
                map.remove(fruitAtLeft);
                }
                left++;
            }
            int currentWindowSize = right - left + 1;
            max_picked = Math.max(max_picked,currentWindowSize);
            
        }
        return max_picked;
        
    }
}