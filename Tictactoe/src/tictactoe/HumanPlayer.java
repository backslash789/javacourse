package tictactoe;

import java.util.Scanner;

public class HumanPlayer extends Player {
    private Scanner scanner;

    public HumanPlayer(char symbol, Scanner scanner) {
        super(symbol);
        this.scanner = scanner;
    }

@Override
public Move makeMove(UltimateBoard board, int limitR, int limitC) {
    int r, c;
    while (true) {
        System.out.print("輪到你了 (" + symbol + ")，請輸入座標 (行 列): ");
        
        // 使用 nextLine() 讀取整行，避免殘留輸入
        String input = scanner.nextLine(); 
        
        // 使用 String.split 分割空白
        String[] parts = input.trim().split("\\s+");

        // 檢查是否剛好輸入了兩個部分
        if (parts.length != 2) {
            System.out.println("格式錯誤！請輸入兩個數字，中間用空白隔開。");
            continue;
        }

        try {
            r = Integer.parseInt(parts[0]);
            c = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            System.out.println("輸入的不是數字！請重新輸入。");
            continue;
        }

        // 最後做邏輯檢查
        if (board.isValidMove(r, c, limitR, limitC)) {
            return new Move(r, c);
        } else {
            System.out.println("無效移動！請檢查限制區域或格子是否被佔用。");
        }
    }
}
}