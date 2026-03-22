package com.celik.backend.controller;

import com.celik.backend.model.Member;
import com.celik.backend.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/members")
public class AdminController {

    @Autowired
    private MemberRepository memberRepository;

    @GetMapping
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Member> getMember(@PathVariable Long id) {
        return memberRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Member> addMember(@RequestBody Member member) {
        return ResponseEntity.status(201).body(memberRepository.save(member));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id, @RequestBody Member updated) {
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

    @PatchMapping("/{id}")
    public ResponseEntity<Member> patchMember(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return memberRepository.findById(id).map(m -> {
            if (updates.containsKey("firstName")) m.setFirstName((String) updates.get("firstName"));
            if (updates.containsKey("lastName")) m.setLastName((String) updates.get("lastName"));
            if (updates.containsKey("email")) m.setEmail((String) updates.get("email"));
            if (updates.containsKey("phone")) m.setPhone((String) updates.get("phone"));
            return ResponseEntity.ok(memberRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id) {
        memberRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}