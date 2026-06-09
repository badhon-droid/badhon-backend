package com.banglagym.gym.controller;

import com.banglagym.gym.model.Member;
import com.banglagym.gym.security.AuthUser;
import com.banglagym.gym.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public List<Member> all(@AuthenticationPrincipal AuthUser user,
                            @RequestParam(value = "status", required = false) String status) {
        return memberService.list(user.gymId(), status);
    }

    @PostMapping
    public Member create(@AuthenticationPrincipal AuthUser user, @RequestBody Member member) {
        return memberService.create(user.gymId(), member);
    }

    @PutMapping("/{id}")
    public Member update(@AuthenticationPrincipal AuthUser user,
                         @PathVariable String id,
                         @RequestBody Member member) {
        return memberService.update(user.gymId(), id, member);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@AuthenticationPrincipal AuthUser user, @PathVariable String id) {
        memberService.delete(user.gymId(), id);
        return ResponseEntity.ok().build();
    }
}
