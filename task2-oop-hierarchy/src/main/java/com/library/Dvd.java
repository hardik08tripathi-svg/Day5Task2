package com.library;

public class Dvd extends LibraryItem {
    public Dvd(String id, String title) { super(id, title); }
    @Override public int loanDays() { return 7; }
}
