package ArraysQues;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergedIntervels {

    class Solution {
    public int[][] merge(int[][] intervals) {

    Arrays.sort(intervals , (a,b)-> Integer.compare(a[0] , b[0]));
    List<int[]> merged = new ArrayList<>();
    int [] curr = intervals[0];
    merged.add(curr);

    for ( int [] next : intervals){
        if ( curr[1] >= next[0]){
            curr[1] = Math.max(curr[1] , next[1]);
        }else {
            curr = next ;
            merged.add(curr );
        }
    }
    return merged.toArray(new int[merged.size()][]);

        
    }
}
    
}
