class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean arr[] = new boolean[101];
        for(int i = 0 ; i < bulbs.size() ; i++){
            int bulb = bulbs.get(i);
            arr[bulb] = !arr[bulb];
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 0 ;i < arr.length ; i++){
            if(arr[i]){
                ans.add(i);
            }  
        }
        return ans;
    }
}