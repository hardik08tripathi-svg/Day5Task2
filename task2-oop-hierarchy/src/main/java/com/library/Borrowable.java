package com.library;

public interface Borrowable {
    void borrow(String member);
    void giveBack();
    boolean isAvailable();
}
