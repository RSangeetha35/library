package com.example.library.entity;

import jakarta.persistence.*;

@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long memberId;

    private String name;

    private int issuedBooksCount;

    private double outstandingFine;

    // Getters and Setters
    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getIssuedBooksCount() {
        return issuedBooksCount;
    }

    public void setIssuedBooksCount(int issuedBooksCount) {
        this.issuedBooksCount = issuedBooksCount;
    }

    public double getOutstandingFine() {
        return outstandingFine;
    }

    public void setOutstandingFine(double outstandingFine) {
        this.outstandingFine = outstandingFine;
    }
}
