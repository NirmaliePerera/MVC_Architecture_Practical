package com.example.demo.repository;

import com.example.demo.model.HelloMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HelloMessageRepository extends JpaRepository<HelloMessage, Long> {
    List<HelloMessage> findByTitle(String title);
    List<HelloMessage> findByTitleContaining(String keyword);
}
