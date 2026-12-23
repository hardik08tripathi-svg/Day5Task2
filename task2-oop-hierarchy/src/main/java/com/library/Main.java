package com.library;

import java.io.IOException;
import java.util.*;
import java.util.logging.*;

public class Main {
    private static final Logger LOG = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        setUpLogging();
        Library library = new Library();
        library.add(new Book("B1", "Clean Code"));
        library.add(new Book("B2", "Effective Java"));
        library.add(new Dvd("D1", "The Social Network"));

        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.print("\n1) List  2) Borrow  3) Return  0) Exit\nChoice: ");
            if (!in.hasNextLine()) break;
            String choice = in.nextLine().trim();
            if (choice.equals("0")) break;
            try {
                switch (choice) {
                    case "1" -> library.all().forEach(System.out::println);
                    case "2" -> {
                        LibraryItem item = library.find(ask(in, "Item ID: "));
                        item.borrow(ask(in, "Member name: "));
                        System.out.println("Borrowed.");
                    }
                    case "3" -> {
                        library.find(ask(in, "Item ID: ")).giveBack();
                        System.out.println("Returned.");
                    }
                    default -> throw new IllegalArgumentException("Invalid choice: " + choice);
                }
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException e) {
                System.out.println("Error: " + e.getMessage());
                LOG.warning(e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("Unexpected error. See library.log");
                LOG.log(Level.SEVERE, "Unexpected error", e);
            }
        }
        System.out.println("Goodbye.");
    }

    private static String ask(Scanner in, String prompt) {
        System.out.print(prompt);
        return in.hasNextLine() ? in.nextLine() : "";
    }

    private static void setUpLogging() {
        try {
            FileHandler file = new FileHandler("library.log", true);
            file.setFormatter(new SimpleFormatter());
            LOG.addHandler(file);
            LOG.setUseParentHandlers(false);
        } catch (IOException e) {
            LOG.warning("Cannot open log file, logging to console: " + e.getMessage());
        }
    }
}
