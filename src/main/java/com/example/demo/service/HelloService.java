package com.example.demo.service;

import com.example.demo.model.HelloMessage;
import com.example.demo.repository.HelloMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HelloService {

    @Autowired
    private HelloMessageRepository messageRepository;

    // Create a new message
    public HelloMessage saveMessage(HelloMessage message) {
        return messageRepository.save(message);
    }

    // Get all messages
    public List<HelloMessage> getAllMessages() {
        return messageRepository.findAll();
    }

    // Get message by ID
    public Optional<HelloMessage> getMessageById(Long id) {
        return messageRepository.findById(id);
    }

    // Get welcome message (default)
    public HelloMessage getWelcomeMessage() {
        return new HelloMessage("Spring MVC Demo", "Hello World from Controller → Service → View");
    }

    // Search by title
    public List<HelloMessage> searchByTitle(String title) {
        return messageRepository.findByTitleContaining(title);
    }

    // Delete message
    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }

    // Update message
    public HelloMessage updateMessage(Long id, HelloMessage updatedMessage) {
        return messageRepository.findById(id).map(message -> {
            message.setTitle(updatedMessage.getTitle());
            message.setContent(updatedMessage.getContent());
            return messageRepository.save(message);
        }).orElse(null);
    }
}

