package com.example.library.model;

import com.example.library.util.Validator;

public class Member {
    private final String memberId;
    private final String name;
    private final String email;

    public Member(String memberId, String name, String email) {
        this.memberId = Validator.requireNonBlank(memberId, "Member ID");
        this.name = Validator.requireNonBlank(name, "Member name");
        this.email = Validator.requireValidEmail(email);
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return name + " (ID: " + memberId + ", Email: " + email + ")";
    }
}
