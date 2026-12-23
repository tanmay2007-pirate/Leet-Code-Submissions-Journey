import java.util.Arrays;
class Solution {

    public long appealSum(String s) {
        int n = s.length();
        int last [] = new int [26];
        Arrays.fill(last ,-1);
        long current = 0;
        long appealsum = 0;
        for(int i = 0 ; i < n ; i++){
            int index = s.charAt(i) - 'a';
            current += i - last[index];
            last[index] = i;
            appealsum += current;
        }
        return appealsum;
    }
}