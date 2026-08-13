package com.office.score;

import java.util.Random;

public class OddEven {
    private final Random random = new Random();

    public String checkOddEven(int number) {
        return number % 2 == 0 ? "짝수" : "홀수";
    }

    public int createNumber() {
        return random.nextInt(100) + 1;
    }

    public boolean play(String choice, int number) {
        return checkOddEven(number).equals(choice);
    }
}
