package com.example.library.repository;

import com.example.library.model.Member;
import java.util.*;

public class MemberRepository {
    private final Map<String, Member> members = new LinkedHashMap<>();

    public void save(Member member) { members.put(member.getMemberId(), member); }
    public Optional<Member> findById(String memberId) {
        return Optional.ofNullable(members.get(memberId));
    }
    public boolean existsById(String memberId) { return members.containsKey(memberId); }
    public List<Member> findAll() { return new ArrayList<>(members.values()); }
}
