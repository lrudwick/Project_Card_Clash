package com.example.project_card_clash;

import com.example.project_card_clash.model.Card;
import com.example.project_card_clash.model.Player;
import com.example.project_card_clash.service.BattleService;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class GameMain {
    public static void main(String[] args) {
        Card dragon = new Card("Ice Dragon", 7, 5, 5);
        Card golem = new Card("Stone Golem", 3, 8, 7);
        Card skeleton = new Card("Armored Skeleton", 2, 3, 3);

        Card knight = new Card("Glass Knight", 4, 1, 2);
        Card king = new Card("The Last King", 10, 4, 12);
        Card wolf = new Card("White Wolf", 5, 4, 4);

        Player p1 = new Player("p1", knight, king, wolf);
        Player p2 = new Player("computer", dragon, golem, skeleton);

        List<Card> playerHand = p1.getHand();
        List<Card> computerHand = p2.getHand();
        //Shuffle computer hand so it "picks" the cards randomly.
        Collections.shuffle(computerHand);

        int turn = 1;
        boolean game_running = true;
        Scanner scan = new Scanner(System.in);
        int selectedCard;

        System.out.println("Welcome to Card Clash! (work-in-progress)");
        System.out.println();

        while (game_running) {
            //Player turn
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

            //Check win condition
            if(p1.hasLost() | p2.hasLost()) {
                System.out.println("Game set!");
                game_running = false;
                break;
            }else {
                turn++;
            }

            //Computer turn
            //Player card select.
            System.out.println("Select a card to send to battle.");
            for (int i = 0; i < playerHand.size(); i++) {
                System.out.println((i+1) + ". " + playerHand.get(i));
            }
            //Player selects card by index (1, 2, 3 -> 0, 1, 2)
            selectedCard = scan.nextInt();
            scan.nextLine();
            p1.setCurrentHand(playerHand.get(selectedCard - 1));

            System.out.println("Turn " + turn + ": Computer");
            System.out.println();

            //Cards selected to battle
            System.out.println("Selected cards: ");
            System.out.println("Attacker: " + p2.getName());
            System.out.println("Card -> " + computerHand.get(0));
            System.out.println();
            System.out.println("Defender: " + p1.getName());
            System.out.println("Card -> " + p1.getCurrentHand());
            System.out.println();
            System.out.println("-----Commencing battle-----");
            System.out.println("Ready... set... CLASH!");
            System.out.println();
            BattleService.resolveBattle(computerHand.get(0), p1.getCurrentHand());

            //Check cards to discard
            if (p1.getCurrentHand().getLife() == 0) {
                System.out.println(p1.getCurrentHand().getName() + " lost all its HP and gets discarded!");
                p1.discard(p1.getCurrentHand());
            } else if (computerHand.get(0).getLife() == 0) {
                System.out.println(computerHand.get(0).getName() + " lost all its HP and gets discarded!");
                computerHand.remove(computerHand.get(0));
            }

            //Check win condition
            if(p1.hasLost() | p2.hasLost()) {
                System.out.println("Game set!");
                if (p1.hasLost()) {
                    System.out.println("Winner: " + p2.getName() + "!");
                }else if (p2.hasLost()) {
                    System.out.println("Winner: " + p1.getName() + "!");
                }
                game_running = false;
                break;
            }else {
                turn++;
            }


        }
        scan.close();
    }




}
