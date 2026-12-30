import java.util.HashMap;
class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        HashMap<String , Integer> map = new HashMap<>();

        for(String s : arr){
            if(map.containsKey(s)){
                map.put(s , map.get(s)+1);
            }else{
                map.put(s , 1);
            }
        }

        int count = 0;
        for(String str : arr){
            if(map.get(str) == 1) count++;
            if(count == k) return str;
        }
        return "";
        
    }
}