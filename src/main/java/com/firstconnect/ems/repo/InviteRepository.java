package com.firstconnect.ems.repo;

import com.firstconnect.ems.domain.InviteStatus;
import com.firstconnect.ems.model.Invite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InviteRepository extends JpaRepository<Invite, Long> {
    Optional<Invite> findByTempCode(String tempCode);
    List<Invite> findByStatus(InviteStatus status);
}
