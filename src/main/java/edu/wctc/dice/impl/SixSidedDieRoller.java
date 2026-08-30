// src/main/java/edu/wctc/dice/impl/SixSidedDieRoller.java
package edu.wctc.dice.impl;

import edu.wctc.dice.iface.DieRoller;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class SixSidedDieRoller implements DieRoller {
    private final Random random = new Random();

    @Override
    public int roll() {
        return random.nextInt(6) + 1;
    }
}
