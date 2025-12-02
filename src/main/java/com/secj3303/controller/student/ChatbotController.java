package com.secj3303.controller.student;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.secj3303.model.student.ChatMessage;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/student")
public class ChatbotController {

    @GetMapping("/chat")
    public String showChatbot(Model model) {
        List<ChatMessage> chatHistory = new ArrayList<>();
        
        // Simulating a conversation history
        chatHistory.add(new ChatMessage("Hi, I've been feeling a bit overwhelmed with exams lately.", "User"));
        chatHistory.add(new ChatMessage("I hear you. Exam stress is very common. Would you like to try a quick breathing exercise, or just talk about what's on your mind?", "Bot"));
        
        model.addAttribute("messages", chatHistory);

        return "student/chatbot";
    }
}