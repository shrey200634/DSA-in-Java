package DynamicProgramming;

import java.util.Arrays;

public class Dungeon {
    class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int row = dungeon.length ;
        int col = dungeon[0].length ;

        int [] []dp = new int [row][col];
        for ( int [] rows : dp ){
            Arrays.fill( rows , -1 );
        } 
        return solve (0,0,dungeon , dp);
        
    }

    //private function
    private int solve ( int i , int j , int [][]nums , int [][] dp   ){
        int row = nums.length ;
        int col = nums[0].length ;

        if ( i>= row || j>= col){
            return Integer.MAX_VALUE;
        }
        if (i ==row -1 && j ==col-1 ){
            return Math.max(1 , 1-nums[i][j]);
        }

        if (dp[i][j] != -1 ){
            return dp[i][j];
        }

        int right = solve(i , j+1 , nums , dp );
        int down = solve (i+1 , j , nums , dp );
        int NextMinHealth = Math.min( right , down );

        int need = NextMinHealth - nums [i][j];
        dp[i][j] = Math.max(1 , need );

        return dp[i][j];

        
        
    }

    // this is the optimal solution for this 
    public int OptimisedSol (int[][] dungeon) {
        int row = dungeon.length;
        int col = dungeon[0].length;
        int[] dp = new int[col + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[col - 1] = 1;

        for (int i = row - 1; i >= 0; i--) {
            for (int j = col - 1; j >= 0; j--) {
                int nextMinHealth = Math.min(dp[j], dp[j + 1]);
                int need = nextMinHealth - dungeon[i][j];
                dp[j] = Math.max(1, need);
            }
        }
        return dp[0];
    }
}
}
    

