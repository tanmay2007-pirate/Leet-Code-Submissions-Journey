import java.util.TreeSet;
class Solution {
    public int secondHighest(String s) {
        
        int highest = -1;
        int sechighest = -1;
        for(char ch : s.toCharArray()){

            if(ch >= 'a' && ch <= 'z'){
                continue;
            }
            int digit = ch - '0';
            if(digit > highest){
                sechighest = highest;
                highest = digit;
            }else if(digit == highest){

            }
            else if(digit > sechighest){
                sechighest = digit;
            }
        }
        return sechighest;
    }
}