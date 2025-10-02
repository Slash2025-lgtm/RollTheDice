package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Dice dice = new Dice();
        int two = 0;
        int four = 0;
        int six = 0;
        int seven = 0;

        int i = 1;
        while (i <= 100) {
            dice.roll();
            int roll1 = dice.getRolled();
            dice.roll();
            int roll2 = dice.getRolled();
            int sum = roll1 + roll2;

            if (sum == 2) {
                two += 1;
            } else if (sum == 4) {
                four += 1;
            } else if (sum == 6) {
                six += 1;
            } else if (sum == 7) {
                seven += 1;
            }
            System.out.println("Roll " + i + ": " + roll1 + " - " + roll2 + " Sum: " + (roll1 + roll2));
            i += 1;
        }

        System.out.println("\n=== Ending Results ===");
        System.out.println("2 counters: " + two);
        System.out.println("4 counters: " + four);
        System.out.println("6 counters: " + six);
        System.out.println("7 counters: " + seven);
    }
}
