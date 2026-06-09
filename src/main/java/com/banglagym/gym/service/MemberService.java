package com.banglagym.gym.service;

import com.banglagym.gym.model.Member;
import com.banglagym.gym.repository.MemberRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public List<Member> list(Long gymId, String status) {
        if (status == null || status.isBlank()) {
            return memberRepository.findByGymId(gymId);
        }
        return memberRepository.findByGymIdAndStatus(gymId, status);
    }

    public Member create(Long gymId, Member incoming) {
        if (incoming.getFullName() == null || incoming.getFullName().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Member name is required.");
        }
        incoming.setId(UUID.randomUUID().toString());
        incoming.setGymId(gymId);
        if (incoming.getStatus() == null || incoming.getStatus().isBlank()) {
            incoming.setStatus("Active");
        }
        if (incoming.getJoinDate() == null || incoming.getJoinDate().isBlank()) {
            incoming.setJoinDate(LocalDate.now().toString());
        }
        return memberRepository.save(incoming);
    }

    public Member update(Long gymId, String id, Member incoming) {
        Member existing = memberRepository.findByIdAndGymId(id, gymId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Member not found."));
        existing.setFullName(incoming.getFullName());
        existing.setPhone(incoming.getPhone());
        existing.setGender(incoming.getGender());
        existing.setAddress(incoming.getAddress());
        existing.setStatus(incoming.getStatus());
        existing.setCurrentPlanId(incoming.getCurrentPlanId());
        existing.setExpiryDate(incoming.getExpiryDate());
        // joinDate is kept as-is (set at creation).
        return memberRepository.save(existing);
    }

    public void delete(Long gymId, String id) {
        Member existing = memberRepository.findByIdAndGymId(id, gymId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Member not found."));
        memberRepository.delete(existing);
    }
}
