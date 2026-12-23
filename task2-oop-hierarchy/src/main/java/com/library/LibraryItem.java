package com.library;

public abstract class LibraryItem implements Borrowable {
    private final String id;
    private final String title;
    private String borrower;

    protected LibraryItem(String id, String title) {
        this.id = require(id, "ID");
        this.title = require(title, "Title");
    }

    static String require(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " cannot be empty");
        return value.trim();
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public abstract int loanDays();

    @Override public boolean isAvailable() { return borrower == null; }

    @Override public void borrow(String member) {
        String name = require(member, "Member name");
        if (!isAvailable()) throw new IllegalStateException(title + " is already borrowed");
        borrower = name;
    }

    @Override public void giveBack() {
        if (isAvailable()) throw new IllegalStateException(title + " was not borrowed");
        borrower = null;
    }

    @Override public String toString() {
        return id + " | " + title + " | " + loanDays() + " days | " + (isAvailable() ? "available" : "with " + borrower);
    }
}
