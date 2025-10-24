package com.park.jpademo.repository;


import com.park.jpademo.domain.Member;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import javax.sql.DataSource;
import java.util.List;
import java.util.Optional;

@SpringBootTest
@Log4j2
public class RepositoryTest {
    @Autowired
    private DataSource dataSource;
    @Autowired
    private MemberRepository memberRepository;
    @Test
    public void MemberInsertTest(){
        Member member = Member.builder()
                .name("홍길동")
                .password("12345")
                .email("abcde7@naver.com")
                .addr("부산남구")
                .build();
        memberRepository.save(member);
    }
    @Test
    public void pageListTest(){
        Page<Member> memberPage = memberRepository.findAll(PageRequest.of(0, 3
        , Sort.by("id").descending()));
        List<Member> members= memberPage.getContent();
        int totalPages = memberPage.getTotalPages();
        log.info("totalPages:{}",totalPages);
        for(Member member:members){
            log.info(member);
        }
    }

    @Test
    public void findAll(){
        List<Member> members = memberRepository.findAll();

        for(Member member : members){
            log.info(member.toString());
        }
    }
    @Test
    public void findById(){
        Member member = memberRepository.findById(1L).get();
        Member member1 = memberRepository.findById(3L).orElse(null);
        log.info(member);
        log.info(member1);
    }

    @Test
    public void updateMember(){
        Member member = memberRepository.findById(1L).get();
        member.setPassword("abbbb");
        member.setAddr("남구");
        memberRepository.save(member);
    }
    @Test
    public void deleteMember(){
        memberRepository.deleteById(5L);
    }

    @Test
    public void findByName(){
        Member member=memberRepository.findByName("홍길동");
        log.info(member);
    }

    @Test
    public void findByNameLike(){
        List<Member> members=memberRepository.findByNameLike("길동");
        for(Member member : members){
            log.info(member);
        }
    }
}

