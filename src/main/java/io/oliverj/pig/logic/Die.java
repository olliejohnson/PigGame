package io.oliverj.pig.logic;

import java.security.SecureRandom;

public class Die {
    private final SecureRandom random;

    public Die() {
        this.random = new SecureRandom();
    }

    public int roll() {
        return this.random.nextInt(1, 7);
    }
}
