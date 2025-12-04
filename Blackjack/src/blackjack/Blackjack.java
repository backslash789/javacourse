package blackjack;

import java.util.Scanner;

public class Blackjack {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("歡迎來到 Java 21點遊戲！");

        boolean keepPlaying = true;

        while (keepPlaying) {
            playRound(scanner);
            
            System.out.println("\n------------------------------");
            System.out.print("想再來一局嗎？ (輸入 Y 繼續，其他鍵退出): ");
            String input = scanner.next();
            if (!input.equalsIgnoreCase("Y")) {
                keepPlaying = false;
            }
            System.out.println("------------------------------\n");
        }

        System.out.println("感謝遊玩，再見！");
        scanner.close();
    }

    public static void playRound(Scanner scanner) {
        // 1. 初始化並洗牌
        Deck deck = new Deck();
        deck.shuffle();

        // 2. 建立手牌
        Hand playerHand = new Hand();
        Hand dealerHand = new Hand();

        // 3. 初始發牌 (每人兩張)
        playerHand.addCard(deck.drawCard());
        dealerHand.addCard(deck.drawCard());
        playerHand.addCard(deck.drawCard());
        dealerHand.addCard(deck.drawCard());

        System.out.println("\n--- 遊戲開始 ---");
        // 顯示莊家第一張牌，第二張蓋著
        System.out.println("莊家的明牌: [" + dealerHand.getCard(0) + "] (另一張蓋牌)");
        System.out.println("你的手牌: " + playerHand + " (點數: " + playerHand.calculatePoints() + ")");

        // 4. 玩家回合 (Player Turn)
        while (true) {
            if (playerHand.calculatePoints() >= 21) {
                break; // 21點或爆牌強制結束回合
            }

            System.out.print("要補牌(Hit)嗎？ (輸入 Y 補牌 / N 停牌): ");
            String action = scanner.next();

            if (action.equalsIgnoreCase("Y")) {
                Card newCard = deck.drawCard();
                playerHand.addCard(newCard);
                System.out.println("你抽到了: [" + newCard + "]");
                System.out.println("目前手牌: " + playerHand + " (點數: " + playerHand.calculatePoints() + ")");
            } else {
                break; // 選擇停牌
            }
        }

        // 5. 判斷玩家是否爆牌
        int playerPoints = playerHand.calculatePoints();
        if (playerPoints > 21) {
            System.out.println("\n你爆牌了！(超過 21 點)");
            System.out.println("莊家獲勝。");
            return; // 回合結束
        }

        // 6. 莊家回合 (Dealer Turn)
        System.out.println("\n--- 莊家開牌 ---");
        System.out.println("莊家手牌: " + dealerHand + " (點數: " + dealerHand.calculatePoints() + ")");

        // 莊家邏輯：小於 17 點必須補牌
        while (dealerHand.calculatePoints() < 17) {
            System.out.println("莊家點數小於 17，補牌中...");
            try { Thread.sleep(1000); } catch (InterruptedException e) {} // 停頓 1 秒增加緊張感
            
            Card newCard = deck.drawCard();
            dealerHand.addCard(newCard);
            System.out.println("莊家抽到了: [" + newCard + "]");
            System.out.println("莊家目前手牌: " + dealerHand + " (點數: " + dealerHand.calculatePoints() + ")");
        }

        // 7. 最終結算
        int dealerPoints = dealerHand.calculatePoints();
        System.out.println("\n--- 最終結果 ---");
        System.out.println("你的點數: " + playerPoints);
        System.out.println("莊家點數: " + dealerPoints);

        if (dealerPoints > 21) {
            System.out.println("莊家爆牌！恭喜你獲勝！");
        } else if (playerPoints > dealerPoints) {
            System.out.println("恭喜你獲勝！");
        } else if (playerPoints < dealerPoints) {
            System.out.println("莊家獲勝。");
        } else {
            System.out.println("平手 (Push)！");
        }
    }
}