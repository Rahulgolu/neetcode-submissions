class Solution {
    public boolean isValidSudoku(char[][] board) {

         Set<Character>[] rows = new HashSet[9];
         Set<Character>[] cols = new HashSet[9];
         Set<Character>[] boxes = new HashSet[9];

        for (int i = 0; i < 9; i++) {
          rows[i] = new HashSet<>();
          cols[i] = new HashSet<>();
          boxes[i] = new HashSet<>();
         }

        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                char values = board[i][j];

                if(values == '.'){
                    continue;
                }

                int boxIndexes = (i/3)*3+(j/3);

                if(!rows[i].add(values)
                 || !cols[j].add(values)
                 || !boxes[boxIndexes].add(values)){
                    return false;
                 }
            }
        }
        return true;
    }
}
