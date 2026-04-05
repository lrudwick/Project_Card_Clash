package com.example.project_card_clash.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Player {

    private String name;
    private List<Card> hand;
    private Card currentHand;

    //Constructor
    public Player(String name, Card card1, Card card2, Card card3) {
        this.name = name;
        hand = new ArrayList<>(List.of(card1, card2, card3));
    }

    //Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setCard(Card card) {
        hand.add(card);
    }

    public void setCurrentHand(Card currentHand) {
        this.currentHand = currentHand;
    }

    //Getters
    public String getName() {
        return name;
    }

    public Card getCurrentHand() {
        return currentHand;
    }

    public Optional<Card> getCard(int index) {
        Card card = hand.get(index);
        if (hand.contains(card)) {
            return Optional.of(card);
        }else {
            return Optional.empty();
        }
    }

    public List<Card> getHand() {
        return hand;
    }


    //Logic
    public void discard(Card card) {
        hand.remove(card);
    }

    public boolean hasLost() {
        return hand.isEmpty();
    }


}
