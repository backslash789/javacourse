package tictactoe;

public class UltimateBoard {
    private SmallBoard[][] smallBoards;

    public UltimateBoard() {
        smallBoards = new SmallBoard[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                smallBoards[i][j] = new SmallBoard();
            }
        }
    }

    // 判斷移動是否合法
    public boolean isValidMove(int r, int c, int limitR, int limitC) {
        if (r < 0 || r > 8 || c < 0 || c > 8) return false;

        int macroR = r / 3;
        int macroC = c / 3;
        int subR = r % 3;
        int subC = c % 3;

        // 1. 檢查是否在限制區域內 (如果 limitR 為 -1 代表自由權)
        if (limitR != -1) {
            if (macroR != limitR || macroC != limitC) return false;
        }

        // 2. 檢查格子是否是空的
        return smallBoards[macroR][macroC].getCell(subR, subC) == ' ';
    }

    // 執行移動
    public void placeMove(int r, int c, char symbol) {
        int macroR = r / 3;
        int macroC = c / 3;
        int subR = r % 3;
        int subC = c % 3;
        smallBoards[macroR][macroC].setCell(subR, subC, symbol);
    }

    // 檢查某個小區域是否滿了 (用於判斷下一手是否有自由權)
    public boolean isSmallBoardFull(int macroR, int macroC) {
        return smallBoards[macroR][macroC].isFull();
    }

    // 計算總分 (遍歷 9 個小棋盤加總)
    public int getTotalScore(char symbol) {
        int total = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                total += smallBoards[i][j].calculateScore(symbol);
            }
        }
        return total;
    }

    // 印出漂亮棋盤
    public void printBoard(int nextLimitR, int nextLimitC, int scoreX, int scoreO) {
        System.out.println("\n============ 目前比分 ============");
        System.out.println("  玩家(X): " + scoreX + "  vs  電腦(O): " + scoreO);
        System.out.println("==================================");
        System.out.println("      0 1 2   3 4 5   6 7 8");
        System.out.println("    +-------+-------+-------+");

        for (int i = 0; i < 9; i++) {
            System.out.print(i + "   | ");
            for (int j = 0; j < 9; j++) {
                int macroR = i / 3;
                int macroC = j / 3;
                int subR = i % 3;
                int subC = j % 3;

                char symbol = smallBoards[macroR][macroC].getCell(subR, subC);

                // 視覺提示：如果是下一手的合法區域，且格子是空的，顯示點號
                boolean isNextZone = (nextLimitR != -1 && macroR == nextLimitR && macroC == nextLimitC);
                
                if (isNextZone && symbol == ' ') {
                    System.out.print(". ");
                } else {
                    System.out.print(symbol + " ");
                }

                if ((j + 1) % 3 == 0) System.out.print("| ");
            }
            System.out.println();
            if ((i + 1) % 3 == 0) {
                System.out.println("    +-------+-------+-------+");
            }
        }
    }
    
    // 在 UltimateBoard.java 裡面加入這個方法
    public char getCellAt(int r, int c) {
        int macroR = r / 3;
        int macroC = c / 3;
        int subR = r % 3;
        int subC = c % 3;
        return smallBoards[macroR][macroC].getCell(subR, subC);
    }
}