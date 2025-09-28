package com.firstconnect.ems.repo;

import com.firstconnect.ems.domain.VerificationChannel;
import com.firstconnect.ems.model.VerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {
    Optional<VerificationToken> findTopByIdentifierAndChannelAndUsedIsFalseOrderByIdDesc(String identifier, VerificationChannel channel);
}
