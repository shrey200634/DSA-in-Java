package HashMap;

import java.util.HashMap;
import java.util.Map;

public class SUbarray {

    class Solution {
    public int subarraysDivByK(int[] nums, int k) {

        Map<Integer , Integer > map = new HashMap<>();
        map.put(0,1 );
        int n = nums.length ;
        int currSum =0 ;
        int count =0 ;

        for ( int num : nums ){
            currSum += num ;

            int rem = ((currSum % k ) + k)%k;
            if (map.containsKey(rem)){
            count += map.get(rem);
            }
            map.put(rem , map.getOrDefault(rem , 0 ) +1 );


        }
        return count ;
        
    }
}
    
}
