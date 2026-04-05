package com.example.project_card_clash.model;

public class Card {

    private String name;
    private int attack;
    private int defense;
    private int life;

    //Getters
    public String getName() {
        return name;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getLife() {
        return life;
    }

    //Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public void setLife(int life) {
        this.life = life;
    }

    public Card(String name, int attack, int defense, int life) {
        this.name = name;
        this.attack = attack;
        this.defense = defense;
        this.life = life;
    }

    public String toString() {
        return ("Name: " + this.name + " ATK: " + this.attack + " DEF: " + this.defense + " HP: " + this.life);
    }

    public void takeDamage(int damage) {
        if (this.life - damage <= 0) {
            this.life = 0;
        } else {
            this.life -= damage;
        }
    }

}
