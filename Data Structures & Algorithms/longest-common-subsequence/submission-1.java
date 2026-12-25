class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] arr = new int[text1.length() + 1][text2.length() + 1];
        int i;
        for(i = 1; i <= text1.length(); i++){


            for(int j = 1; j <= text2.length(); j++){
                if(text1.charAt(i-1) == text2.charAt(j-1)){
                        //System.out.print("" + text1.charAt(i-1) + " and " + text2.charAt(j-1) + " are the same.");
                    arr[i][j] = arr[i-1][j-1] + 1;
                } else {
                    //System.out.print("" + text1.charAt(i-1) + " and " + text2.charAt(j-1) + " are different.");
                    arr[i][j] = Math.max(arr[i-1][j], arr[i][j-1]);
                }
            

            } 

            //System.out.print(" Row " + i + " done.");

        }

        // for(i = 1; i <= text1.length(); i++){
        //         for(int j = 1; j <= text2.length(); j++){
        //             System.out.print(arr[i][j]);
        //         }
        //         System.out.println();
        //      }
              return arr[text1.length()][text2.length()];

        
        
        
        
        





        
    }
}
