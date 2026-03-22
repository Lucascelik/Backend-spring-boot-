package com.celik.backend.controller;

import com.celik.backend.model.Member;
import com.celik.backend.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/mypages/members")
public class MyPagesController {

    @Autowired
    private MemberRepository memberRepository;

    @GetMapping
    public List<Member> getMembers() {
        return memberRepository.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id,
                                               @RequestBody Member updated,
                                               Principal principal) {
        Member loggedIn = memberRepository.findByEmail(principal.getName()).orElse(null);

        if (loggedIn == null || !loggedIn.getId().equals(id)) {
            return ResponseEntity.status(403).build();
        }

        return memberRepository.findById(id).map(m -> {
            m.setFirstName(updated.getFirstName());
            m.setLastName(updated.getLastName());
            m.setEmail(updated.getEmail());
            m.setPhone(updated.getPhone());
            m.setDateOfBirth(updated.getDateOfBirth());
            m.setAddress(updated.getAddress());
            return ResponseEntity.ok(memberRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }
}