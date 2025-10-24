package com.toshika.repository;

import com.toshika.modal.Invitation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvitationRepository extends JpaRepository<Invitation,Long> {

    Invitation findByToken(String Token);

    Invitation findByEmail(String userEmail);

}
