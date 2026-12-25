class Solution {

    static char[][] box;
    static int Y;
    static int X;

    static void gravity(int y, int x){
        if(y == X - 1 || box[y + 1][x] == '*' || box[y + 1][x] == '#'){
            return;
        }
        if(box[y + 1][x] == '.'){
            box[y][x] = '.';
            box[y + 1][x] = '#';
            gravity(y + 1, x);
        }
    }

    static public char[][] rotateTheBox(char[][] boxGrid) {
        Y = boxGrid.length;
        X = boxGrid[0].length;

        box = new char[X][Y];
        for(int i = 0; i < Y; i++){
            for(int j = 0; j < X; j++){
                box[j][Y - i - 1] = boxGrid[i][j];
            }
        }
        
        for(int i = X - 1; i >= 0; i--){
            for(int j = 0; j < Y; j++){
                if(box[i][j] == '#'){
                    gravity(i, j);
                }
            }
        }

        return box;
    }
}