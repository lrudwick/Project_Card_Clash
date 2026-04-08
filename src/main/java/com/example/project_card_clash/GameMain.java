package com.example.project_card_clash;

import com.example.project_card_clash.model.Card;
import com.example.project_card_clash.model.CardType;
import com.example.project_card_clash.model.Player;
import com.example.project_card_clash.service.BattleService;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class GameMain {
    public static void main(String[] args) {
        Card dragon = new Card("Glacial Dragon", CardType.PRIMAL, 7, 5, 5);
        Card golem = new Card("Lead Golem", CardType.PRIMAL, 3, 8, 7);
        Card skeleton = new Card("Armored Skeleton", CardType.WITHERED, 2, 3, 3);

        Card knight = new Card("Glass Knight", CardType.WITHERED, 4, 1, 2);
        Card king = new Card("The Grave-Dragger", CardType.WITHERED, 10, 4, 12);
        Card wolf = new Card("White Wolf", CardType.ASTRAL, 5, 4, 4);

        Player p1 = new Player("p1", knight, king, wolf);
        Player p2 = new Player("computer", dragon, golem, skeleton);

        System.out.println("Welcome to Card Clash! (work-in-progress)");
        System.out.println();

        boolean game_running = true;

        while (game_running) {
            callTurn(p1, p2);
            if(checkWinCondition(p1, p2)) {
                callTurn(p2, p1);
            }else game_running = false;
        }
    }

    public static void callTurn(Player p1, Player p2) {
        List<Card> playerHand = p1.getHand();
        List<Card> computerHand = p2.getHand();
        //Shuffle computer hand so it "picks" the cards randomly.
        Collections.shuffle(computerHand);

        int turn = 1;
        Scanner scan = new Scanner(System.in);
        int selectedCard;

        //Player card select.
        System.out.println("Select a card to send to battle.");
        for (int i = 0; i < playerHand.size(); i++) {
            System.out.println((i+1) + ". " + playerHand.get(i));
        }
        //Player selects card by index (1, 2, 3 -> 0, 1, 2)
        selectedCard = scan.nextInt();
        scan.nextLine();
        p1.setCurrentHand(playerHand.get(selectedCard - 1));

        System.out.println("Turn " + turn + ": Player");
        System.out.println();

        //Cards selected to battle
        System.out.println("Selected cards: ");
        System.out.println("Attacker: " + p1.getName());
        System.out.println("Card -> " + p1.getCurrentHand());
        System.out.println();
        System.out.println("Defender: " + p2.getName());
        System.out.println("Card -> " + computerHand.get(0));
        System.out.println();
        System.out.println("-----Commencing battle-----");
        System.out.println("Ready... set... CLASH!");
        System.out.println();
        BattleService.resolveBattle(p1.getCurrentHand(), computerHand.get(0));

        //Check cards to discard
        if (p1.getCurrentHand().getLife() == 0) {
            System.out.println(p1.getCurrentHand().getName() + " lost all its HP and gets discarded!");
            p1.discard(p1.getCurrentHand());
        } else if (computerHand.get(0).getLife() == 0) {
            System.out.println(computerHand.get(0).getName() + " lost all its HP and gets discarded!");
            computerHand.remove(computerHand.get(0));
        }
        scan.close();
    }

    public static boolean checkWinCondition(Player p1, Player p2) {
        //Check win condition
        if(p1.hasLost() || p2.hasLost()) {
            System.out.println("Game set!");
            return false;
        }else {
            return true;
        }
    }

}
