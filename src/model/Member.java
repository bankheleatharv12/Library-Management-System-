
package model;

import interfaces.Borrowable;

public abstract class Member implements Borrowable {

    private static int idCounter = 1;

    protected int memberId;
    protected String name;
    protected String email;

    public Member(String name, String email) {

    if (name == null || name.trim().isEmpty()) {
        throw new IllegalArgumentException("Member name cannot be empty.");
    }

    if (email == null || !email.contains("@")) {
        throw new IllegalArgumentException("Invalid email address.");
    }

    this.memberId = idCounter++;
    this.name = name;
    this.email = email;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public abstract int getBorrowingLimit();

    public abstract int getLoanPeriodDays();

    public abstract double calculateFine(long overdueDays);

    @Override
    public String toString() {

        return "Member ID: " + memberId +
                "\nName: " + name +
                "\nEmail: " + email;
    }
}

