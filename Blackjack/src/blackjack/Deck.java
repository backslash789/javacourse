package blackjack;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    private ArrayList<Card> cards;

    public Deck() {
        cards = new ArrayList<>();
        String[] suits = {"♠", "♥", "♦", "♣"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        // 對應的點數 (A 先預設為 11)
        int[] values =   {2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 11};

        for (String suit : suits) {
            for (int i = 0; i < ranks.length; i++) {
                cards.add(new Card(suit, ranks[i], values[i]));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card drawCard() {
        if (cards.isEmpty()) {
            System.out.println("牌發完了！重新洗牌...");
            // 如果牌沒了，這裡簡單處理：重新建立一副新牌並洗牌
            Deck newDeck = new Deck();
            newDeck.shuffle();
            this.cards = newDeck.cards; 
        }
        return cards.remove(cards.size() - 1);
    }
}