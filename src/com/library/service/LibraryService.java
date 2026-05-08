package com.library.service;

import com.library.dao.*;

public class LibraryService {
    private BookDAO bookDAO = new BookDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    public boolean issueBook(int bookId, int memberId) {
        return transactionDAO.issueBook(bookId, memberId);
    }
}
