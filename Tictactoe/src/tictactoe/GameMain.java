package tictactoe;

import java.util.Scanner;

public class GameMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UltimateBoard board = new UltimateBoard();

        // 設定玩家：X 是真人，O 是電腦
        Player human = new HumanPlayer('X', scanner);
        Player computer = new ComputerPlayer('O');

        Player currentPlayer = human; // 真人先手
        int limitR = -1; // -1 代表自由權 (一開始可以下任意處)
        int limitC = -1;
        int totalMoves = 0;
        int maxMoves = 81;

        System.out.println("歡迎來到 雙重井字棋 (人機對戰版)！");
        
        while (totalMoves < maxMoves) {
            // 1. 印出棋盤
            board.printBoard(limitR, limitC, board.getTotalScore('X'), board.getTotalScore('O'));

            // 2. 顯示提示
            if (limitR == -1) {
                System.out.println("目前狀態: [自由權] 可以下在任意空格！");
            } else {
                System.out.println("目前狀態: 必須下在區域 (" + limitR + ", " + limitC + ")");
            }

            // 3. 獲取並執行移動 (多型：不管你是人還是電腦，我都呼叫 makeMove)
            Move move = currentPlayer.makeMove(board, limitR, limitC);
            board.placeMove(move.row, move.col, currentPlayer.getSymbol());
            totalMoves++;

            // 4. 計算下一手的限制區域
            int targetMacroR = move.row % 3;
            int targetMacroC = move.col % 3;

            // 如果目標區域滿了，給予自由權
            if (board.isSmallBoardFull(targetMacroR, targetMacroC)) {
                limitR = -1;
                limitC = -1;
            } else {
                limitR = targetMacroR;
                limitC = targetMacroC;
            }

            // 5. 交換玩家
            currentPlayer = (currentPlayer == human) ? computer : human;
        }

        // 遊戲結束
        int finalScoreX = board.getTotalScore('X');
        int finalScoreO = board.getTotalScore('O');
        board.printBoard(-1, -1, finalScoreX, finalScoreO);
        
        System.out.println("\n遊戲結束！");
        if (finalScoreX > finalScoreO) {
            System.out.println("恭喜你贏了！");
        } else if (finalScoreO > finalScoreX) {
            System.out.println("電腦贏了，再接再厲！");
        } else {
            System.out.println("平手！");
        }
        
        scanner.close();
    }
}
