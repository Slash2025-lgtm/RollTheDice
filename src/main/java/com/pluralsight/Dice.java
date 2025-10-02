package com.pluralsight;

public class Dice {
    private int two;
    private int four;
    private int six;
    private int seven;
    private int rolled;

    public Dice() {
        this.two = 0;
        this.four = 0;
        this.six = 0;
        this.seven = 0;
    }

    public void roll() {
        int rollChance = (int)(Math.random() * 6) + 1;
        rolled = rollChance;

    }

    public int getRolled() {
        return rolled;
    }

    public int getTwo() {
        return two;
    }

    public int getFour() {
        return four;
    }

    public int getSix() {
        return six;
    }

    public int getSeven() {
        return seven;
    }
}
