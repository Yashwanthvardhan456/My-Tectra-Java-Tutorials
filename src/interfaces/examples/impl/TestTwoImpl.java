package interfaces.examples.impl;

import interfaces.examples.Test;

public class TestTwoImpl implements Test {
    @Override
    public int addition(int a, int b) {
        return 0;
    }

    @Override
    public int subtraction(int a, int b) {
        return 0;
    }

    @Override
    public int multiplication(int a, int b) {
        return 0;
    }

    @Override
    public int division(int a, int b) {
        return 0;
    }

    @Override
    public void welcome() {
        System.out.println("This message is coming from Test Two Implementation");
    }
}
