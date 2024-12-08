package main;

public interface UsageGen<T extends Number, X extends UsageGen> {

    boolean isStorage();
    T getSize();
    X switchType();



}

