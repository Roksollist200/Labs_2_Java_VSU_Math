package org.example.library;

public class MutableInteger {
    private int value;

    public MutableInteger(int value) {
        this.value = value;
    }

    public int get() {
        return value;
    }

    public void set(int newValue) {
        value = newValue;
    }

    public void increment() {
        value++;
    }

    public void decrement() {
        value--;
    }
}
