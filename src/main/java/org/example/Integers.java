package org.example;

import java.io.Serial;
import java.io.Serializable;

public class Integers implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private int a;
    private int b;
    private int sum;

    public Integers(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public void setA(int a) {
        this.a = a;
    }

    public void setB(int b) {
        this.b = b;
    }


    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public int getSum() {
        return sum;
    }
}
