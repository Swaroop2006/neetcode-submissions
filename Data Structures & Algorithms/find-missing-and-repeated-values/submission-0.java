class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int size = n*n;
        int[] freq = new int[size+1];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                freq[grid[i][j]]++;
            }
        }

        int repeated = -1;
        int missing = -1;
        for(int i=1;i<=size;i++){

            if(freq[i] == 2){
                repeated = i;
            }

            if(freq[i] == 0){
                missing = i;
            }

        }

        return new int[]{repeated,missing};
    }
}