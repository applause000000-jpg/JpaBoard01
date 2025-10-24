package com.park.jpademo.repository;

import com.park.jpademo.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface MemberRepository extends JpaRepository<Member, Long> {
    Member findByName(String name);
    //Member findByUsername(String name);
    List<Member> findByNameLike(String name);
}
