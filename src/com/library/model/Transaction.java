package com.library.model;

import java.util.Date;

public class Transaction {
    private int id, bookId, memberId;
    private Date issueDate, returnDate;

    public Transaction(int bookId, int memberId, Date issueDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
    }

    public int getBookId() { return bookId; }
    public int getMemberId() { return memberId; }
}