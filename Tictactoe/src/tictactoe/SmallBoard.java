package tictactoe;


public class SmallBoard {
    private char[][] cells;

    public SmallBoard() {
        cells = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                cells[i][j] = ' ';
            }
        }
    }

    public char getCell(int r, int c) {
        return cells[r][c];
    }

    public void setCell(int r, int c, char symbol) {
        cells[r][c] = symbol;
    }

    public boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (cells[i][j] == ' ') return false;
            }
        }
        return true;
    }

    // 計算這個九宮格內，某個玩家連成了幾條線
    public int calculateScore(char symbol) {
        int lines = 0;
        // 橫線
        for (int i = 0; i < 3; i++) {
            if (cells[i][0] == symbol && cells[i][1] == symbol && cells[i][2] == symbol) lines++;
        }
        // 直線
        for (int j = 0; j < 3; j++) {
            if (cells[0][j] == symbol && cells[1][j] == symbol && cells[2][j] == symbol) lines++;
        }
        // 對角線
        if (cells[0][0] == symbol && cells[1][1] == symbol && cells[2][2] == symbol) lines++;
        if (cells[0][2] == symbol && cells[1][1] == symbol && cells[2][0] == symbol) lines++;

        return lines;
    }
}