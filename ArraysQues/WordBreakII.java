package ArraysQues;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreakII {

    class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        int n = s.length();

        Set <String> dict = new HashSet<>(wordDict);
        List<String>[] memo = new List[s.length() +1 ];

        return dfs(0,s,dict, memo);

    }

    private List<String> dfs ( int start , String s , Set<String> dict , List<String> [] memo ){

        int  n = s.length();

        if ( memo[start] != null ){
            return memo[start];
        }
        List<String> res = new ArrayList<>();
        if (start ==n ){
            res.add("");
            return res ; 
        }

        for ( int end = start +1 ; end <= n ; end ++){
            String word = s.substring(start , end );
            if (dict.contains(word)){
                for (String tail : dfs(end, s, dict, memo)) {
                    res.add(tail.isEmpty() ? word : word + " " + tail);
                }
            }
        }
        return memo[start] = res ;



    }
}
    
}
