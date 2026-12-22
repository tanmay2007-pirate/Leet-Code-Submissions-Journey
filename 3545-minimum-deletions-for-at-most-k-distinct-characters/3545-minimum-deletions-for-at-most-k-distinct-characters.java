import java.util.Arrays;
class Solution {
    public int minDeletion(String s, int k) {
        
        int arr [] = new int [26];

        for(int i = 0 ; i < s.length() ; i++){
            arr[s.charAt(i) - 'a']++;
        }
        int count = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] != 0){
                count++;
            }
        }
        
        if(count <= k){
            return 0;
        }
        else{
            Arrays.sort(arr);
            int sum = 0;
            for(int i = 0 ; i < 26 && count > k ; i++){
                if(arr[i] != 0){
                    sum += arr[i];
                    count--;
                }
            }
            return sum;
        }

    }
}