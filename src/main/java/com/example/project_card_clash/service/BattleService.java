package com.example.project_card_clash.service;

import com.example.project_card_clash.model.Card;

import java.util.Optional;

public class BattleService {

    public static void resolveBattle(Card attacker, Card defender) {
        int atk = attacker.getAttack();
        int def = defender.getDefense();

            System.out.println(attacker.getName() + " strikes!");

            if (atk > def) {
                int damage = calculateDamage(atk, def);
                defender.takeDamage(damage);
                System.out.println(damage + " damage dealt to " + defender.getName());
            } else if (atk < def) {
                int damage = calculateDamage(atk, def);
                attacker.takeDamage(damage);
                System.out.println(defender.getName() + " resists the attack!");
                System.out.println(attacker.getName() + " received " + damage + " damage in return!");
            } else {
                System.out.println("Stalemate! No one receives damage!");
            }
    }

    public static int calculateDamage(int atk, int def) {
        return Math.abs(atk-def);
    }



}
