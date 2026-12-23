package com.library;

import java.util.*;

public class Library {
    private final Map<String, LibraryItem> items = new LinkedHashMap<>();

    public void add(LibraryItem item) {
        if (items.putIfAbsent(item.getId(), item) != null)
            throw new IllegalArgumentException("Duplicate ID: " + item.getId());
    }

    public LibraryItem find(String id) {
        LibraryItem item = items.get(LibraryItem.require(id, "ID"));
        if (item == null) throw new NoSuchElementException("No item with ID: " + id.trim());
        return item;
    }

    public Collection<LibraryItem> all() { return Collections.unmodifiableCollection(items.values()); }
}
