class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        boolean arr[] = new boolean[100+1];
        

        for(int i = 0 ; i < bulbs.size() ; i++){
            arr[bulbs.get(i)] = !arr[bulbs.get(i)];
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