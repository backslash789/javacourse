package tictactoe;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//電腦玩家 (包含策略邏輯 Level 3)
class ComputerPlayer extends Player {
 private Random random;

 public ComputerPlayer(char symbol) {
     super(symbol);
     this.random = new Random();
 }

 @Override
 public Move makeMove(UltimateBoard board, int limitR, int limitC) {
     System.out.println("電腦正在思考...");
     
     // 1. 找出所有合法步
     List<Move> validMoves = new ArrayList<>();
     for (int r = 0; r < 9; r++) {
         for (int c = 0; c < 9; c++) {
             if (board.isValidMove(r, c, limitR, limitC)) {
                 validMoves.add(new Move(r, c));
             }
         }
     }

     // --- 策略層 ---

     // 策略 1: 進攻 (如果這一步能得分)
     for (Move move : validMoves) {
         if (isWinningMove(board, move, this.symbol)) {
             System.out.println("電腦進攻: " + move.row + " " + move.col);
             return move;
         }
     }

     // 策略 2: 防守 (如果這一步對手會得分)
     char opponentSymbol = (this.symbol == 'X') ? 'O' : 'X';
     for (Move move : validMoves) {
         if (isWinningMove(board, move, opponentSymbol)) {
             System.out.println("電腦防守: " + move.row + " " + move.col);
             return move;
         }
     }

     // 策略 3: 聰明佈局 (Level 3)
     // 篩選：盡量不要把對手送去一個「他已經聽牌」的九宮格，也不要送他「自由權」
     List<Move> smartMoves = new ArrayList<>();
     for (Move m : validMoves) {
         int targetMacroR = m.row % 3;
         int targetMacroC = m.col % 3;
         
         boolean givesFreeMove = board.isSmallBoardFull(targetMacroR, targetMacroC);
         boolean sendsToDangerZone = opponentHasTwoInRow(board, targetMacroR, targetMacroC);

         // 如果這一步既不會送自由權，也不會送去危險區，那就是好步
         if (!givesFreeMove && !sendsToDangerZone) {
             smartMoves.add(m);
         }
     }

     // 如果有聰明步，優先從聰明步裡選
     if (!smartMoves.isEmpty()) {
         // 優先搶佔中間
         for(Move m : smartMoves) {
             if(m.row % 3 == 1 && m.col % 3 == 1) return m;
         }
         return smartMoves.get(random.nextInt(smartMoves.size()));
     }
     
     // 如果沒有聰明步 (代表不管怎麼下都會送分或送權限)，那就退而求其次：
     // 至少不要送自由權 (如果可以的話)
     List<Move> notBadMoves = new ArrayList<>();
     for(Move m : validMoves) {
          int targetMacroR = m.row % 3;
          int targetMacroC = m.col % 3;
          if (!board.isSmallBoardFull(targetMacroR, targetMacroC)) {
              notBadMoves.add(m);
          }
     }
     
     if (!notBadMoves.isEmpty()) {
         return notBadMoves.get(random.nextInt(notBadMoves.size()));
     }

     // 4. 最後手段：只能隨機
     if (!validMoves.isEmpty()) {
         return validMoves.get(random.nextInt(validMoves.size()));
     }

     return null; // Should not happen
 }

 // 模擬判斷：在 move 位置下 symbol 是否會連線 (進攻/防守用)
 private boolean isWinningMove(UltimateBoard board, Move move, char checkSymbol) {
     int r = move.row;
     int c = move.col;
     int startR = (r / 3) * 3;
     int startC = (c / 3) * 3;
     int localR = r % 3;
     int localC = c % 3;

     // 檢查橫線
     boolean rowWin = true;
     for (int k = 0; k < 3; k++) {
         if (k == localC) continue;
         if (board.getCellAt(startR + localR, startC + k) != checkSymbol) {
             rowWin = false; break;
         }
     }
     if (rowWin) return true;

     // 檢查直線
     boolean colWin = true;
     for (int k = 0; k < 3; k++) {
         if (k == localR) continue;
         if (board.getCellAt(startR + k, startC + localC) != checkSymbol) {
             colWin = false; break;
         }
     }
     if (colWin) return true;

     // 檢查主對角線
     if (localR == localC) {
         boolean diag1Win = true;
         for (int k = 0; k < 3; k++) {
             if (k == localR) continue;
             if (board.getCellAt(startR + k, startC + k) != checkSymbol) {
                 diag1Win = false; break;
             }
         }
         if (diag1Win) return true;
     }

     // 檢查副對角線
     if (localR + localC == 2) {
         boolean diag2Win = true;
         for (int k = 0; k < 3; k++) {
             if (k == localR) continue;
             if (board.getCellAt(startR + k, startC + (2 - k)) != checkSymbol) {
                 diag2Win = false; break;
             }
         }
         if (diag2Win) return true;
     }

     return false;
 }
 
 // --- 這裡就是你原本缺少的那個方法 ---
 
 // 檢查指定的九宮格 (macroR, macroC) 內，對手是否已經聽牌
 private boolean opponentHasTwoInRow(UltimateBoard board, int macroR, int macroC) {
     char opponent = (this.symbol == 'X') ? 'O' : 'X';
     int startR = macroR * 3;
     int startC = macroC * 3;

     for (int i = 0; i < 3; i++) {
         if (checkLine(board, startR + i, startC, startR + i, startC + 1, startR + i, startC + 2, opponent)) return true;
     }
     for (int j = 0; j < 3; j++) {
         if (checkLine(board, startR, startC + j, startR + 1, startC + j, startR + 2, startC + j, opponent)) return true;
     }
     if (checkLine(board, startR, startC, startR + 1, startC + 1, startR + 2, startC + 2, opponent)) return true;
     if (checkLine(board, startR, startC + 2, startR + 1, startC + 1, startR + 2, startC, opponent)) return true;

     return false;
 }

 private boolean checkLine(UltimateBoard board, int r1, int c1, int r2, int c2, int r3, int c3, char target) {
     int countTarget = 0;
     int countEmpty = 0;
     char c_1 = board.getCellAt(r1, c1);
     char c_2 = board.getCellAt(r2, c2);
     char c_3 = board.getCellAt(r3, c3);
     
     if (c_1 == target) countTarget++; else if (c_1 == ' ') countEmpty++;
     if (c_2 == target) countTarget++; else if (c_2 == ' ') countEmpty++;
     if (c_3 == target) countTarget++; else if (c_3 == ' ') countEmpty++;

     return (countTarget == 2 && countEmpty == 1);
 }
}