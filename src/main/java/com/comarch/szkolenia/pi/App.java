package com.comarch.szkolenia.pi;

import java.util.Random;

public class App {
    public static void main(String[] args) {
        long allPoints = 10000000000L;
        long circlePoints = 0;
        Random random = new Random();

        long timeStart = System.currentTimeMillis();

        for(long i = 0; i < allPoints; i++) {
            double x = random.nextDouble() * 2 - 1;
            double y = random.nextDouble() * 2 - 1;
            if(x*x + y*y <= 1) {
                circlePoints++;
            }
        }

        long timeEnd = System.currentTimeMillis();

        double pi = (4.0 * circlePoints) / (double) allPoints;
        System.out.println("Estimated value of Pi: " + pi);
        System.out.println("Time taken: " + (timeEnd - timeStart) + " ms");
    }
}
