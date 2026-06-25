package com.ssafy.arnnect.member.application.service;

import com.ssafy.arnnect.member.domain.entity.Member;
import com.ssafy.arnnect.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class MemberSensitiveDataMigrationRunner implements ApplicationRunner {

    private final MemberRepository memberRepository;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        List<Member> legacyMembers = memberRepository.findAll().stream()
                .filter(Member::requiresSensitiveDataMigration)
                .toList();

        if (legacyMembers.isEmpty()) {
            return;
        }

        memberRepository.saveAll(legacyMembers);
        log.info("Migrated {} member records to encrypted personal data storage", legacyMembers.size());
    }
}
