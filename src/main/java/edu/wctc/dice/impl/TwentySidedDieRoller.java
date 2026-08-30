// src/main/java/edu/wctc/dice/impl/TwentySidedDieRoller.java
package edu.wctc.dice.impl;

import edu.wctc.dice.iface.DieRoller;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@Primary
public class TwentySidedDieRoller implements DieRoller {
    private final Random random = new Random();

    @Override
    public int roll() {
        return random.nextInt(20) + 1;
    }
}
