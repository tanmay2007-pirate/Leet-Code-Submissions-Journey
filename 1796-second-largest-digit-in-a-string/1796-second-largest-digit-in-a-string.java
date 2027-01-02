import java.util.TreeSet;
class Solution {
    public int secondHighest(String s) {
        
        TreeSet<Integer> set = new TreeSet<>();
        for(int i = 0 ; i < s.length() ; i++){
            if(s.charAt(i) >= '0' && s.charAt(i) <= '9'){
                set.add(s.charAt(i)-'0');
            }
        }
        if(set.size() < 2){
            return -1;
        }
        return set.lower(set.last());
    }
}