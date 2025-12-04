package tictactoe;

public abstract class Player {
    protected char symbol; // 'X' 或 'O'

    public Player(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    // 抽象方法：讓子類別自己去實作怎麼下棋
    public abstract Move makeMove(UltimateBoard board, int limitR, int limitC);
}