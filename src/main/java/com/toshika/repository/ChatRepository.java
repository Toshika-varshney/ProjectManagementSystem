package com.toshika.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.toshika.modal.Chat;

public interface ChatRepository extends JpaRepository<Chat,Long> {
}
