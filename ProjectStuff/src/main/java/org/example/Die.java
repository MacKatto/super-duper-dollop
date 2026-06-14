package org.example;
/**
 * @author pialaddo
 *
 */
public class Die {
    private int number, max;
    private final int MIN=1;

    /**
     * inital constructor
     */
    public Die(){
        this.max=6;
        this.number=(int)(Math.random()*(max-MIN)+MIN);
    }

    /**
     * another consturctor to set max value
     */
     public Die(int max){
        this.max=max;
        this.number=(int)(Math.random()*(max-MIN)+MIN);
     }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getMax() {
        return max;
    }

    public void setMax(int max) {
        this.max = max;
    }
}
