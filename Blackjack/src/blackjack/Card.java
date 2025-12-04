package blackjack;

public class Card {
    private String suit; // 花色
    private String rank; // 點數名稱 (A, 2, ..., K)
    private int value;   // 實際數值

    public Card(String suit, String rank, int value) {
        this.suit = suit;
        this.rank = rank;
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public String getRank() {
        return rank;
    }

    @Override
    public String toString() {
        return suit + rank;
    }
}