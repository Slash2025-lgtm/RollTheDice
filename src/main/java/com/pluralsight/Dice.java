package com.pluralsight;

public class Dice {
    private int rolled;
    private int rollChance;
    public Dice() {
        this.rolled = 0;
        this.rollChance = 0;
    }

    public void roll() {
        rollChance = (int)(Math.random() * 6) + 1;
        rolled = rollChance;
    }

    public int getRolled() {
        return rolled;
    }
}
