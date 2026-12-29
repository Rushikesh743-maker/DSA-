import java.util.*;
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int n=candies.length;
        int max=0;
        for (int i=0;i<n;i++){
            if(candies[i]>max){
                max=candies[i];
            }
        }
        int total=0;
        List<Boolean> result = new ArrayList<>();;
        for (int i=0;i<n;i++){
            total=candies[i]+extraCandies;
            if(total>=max){
                result.add(true);
            }else{
                result.add(false);
            }
        }
        return result;
    }
}