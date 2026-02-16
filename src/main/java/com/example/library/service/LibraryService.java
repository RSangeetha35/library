package com.example.library.service;

import com.example.library.entity.*;
import com.example.library.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private IssueRecordRepository issueRecordRepository;

    // ================= BOOK CRUD =================

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    // ================= ISSUE BOOK =================
    @Transactional
    public String issueBook(Long memberId, Long bookId) {

        Optional<Member> memberOpt = memberRepository.findById(memberId);
        Optional<Book> bookOpt = bookRepository.findById(bookId);

        if (memberOpt.isEmpty() || bookOpt.isEmpty())
            return "Invalid Member or Book ID";

        Member member = memberOpt.get();
        Book book = bookOpt.get();

        if (member.getIssuedBooksCount() >= 3)
            return "Member already holds 3 books";

        if (member.getOutstandingFine() > 0)
            return "Member has unpaid fines";

        if (book.getAvailableCopies() <= 0)
            return "Book not available";

        IssueRecord record = new IssueRecord();
        record.setMemberId(member.getMemberId());
        record.setBookId(book.getBookId());
        record.setIssueDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14));
        record.setReturnDate(null);
        record.setReturned(false); // IMPORTANT

        issueRecordRepository.save(record);

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        member.setIssuedBooksCount(member.getIssuedBooksCount() + 1);

        bookRepository.save(book);
        memberRepository.save(member);

        return "Book Issued Successfully";
    }

    // ================= RETURN BOOK =================
    @Transactional
    public String returnBook(Long recordId) {

        Optional<IssueRecord> recordOpt = issueRecordRepository.findById(recordId);

        if (recordOpt.isEmpty())
            return "Invalid Record ID";

        IssueRecord record = recordOpt.get();

        if (record.getReturnDate() != null)
            return "Book already returned";

        // set return date + returned flag
        record.setReturnDate(LocalDate.now());
        record.setReturned(true); // IMPORTANT FIX

        long lateDays = ChronoUnit.DAYS.between(record.getDueDate(), LocalDate.now());
        double fine = lateDays > 0 ? lateDays * 5 : 0;

        Member member = memberRepository.findById(record.getMemberId()).orElse(null);
        Book book = bookRepository.findById(record.getBookId()).orElse(null);

        if (member == null || book == null)
            return "Member or Book not found";

        member.setOutstandingFine(member.getOutstandingFine() + fine);

        // prevent negative issued count
        if (member.getIssuedBooksCount() > 0) {
            member.setIssuedBooksCount(member.getIssuedBooksCount() - 1);
        }

        book.setAvailableCopies(book.getAvailableCopies() + 1);

        issueRecordRepository.save(record);
        memberRepository.save(member);
        bookRepository.save(book);

        return "Book Returned Successfully. Fine: ₹" + fine;
    }

    // ================= PAY FINE =================
    public String payFine(Long memberId, double amount) {

        Optional<Member> memberOpt = memberRepository.findById(memberId);

        if (memberOpt.isEmpty())
            return "Invalid Member ID";

        Member member = memberOpt.get();

        if (amount <= 0)
            return "Payment amount must be greater than 0";

        if (member.getOutstandingFine() == 0)
            return "No fine to pay";

        if (amount > member.getOutstandingFine())
            return "Amount exceeds outstanding fine";

        member.setOutstandingFine(member.getOutstandingFine() - amount);
        memberRepository.save(member);

        return "Fine paid successfully. Remaining fine: ₹" + member.getOutstandingFine();
    }
}
