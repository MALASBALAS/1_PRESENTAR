package es.etgp.psp.balas.utils;

import java.util.concurrent.ThreadLocalRandom;

public class Aleatorio {
    public static int min = 0;

    public static int getRandomInt(int max) {

        return ThreadLocalRandom.current().nextInt(min, max);
    }

}
