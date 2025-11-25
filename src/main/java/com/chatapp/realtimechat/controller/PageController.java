package com.chatapp.realtimechat.controller;

import com.chatapp.realtimechat.repository.ChatRoomRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.security.Principal;

@Controller
public class PageController {
    private final ChatRoomRepository roomRepo;
    public PageController(ChatRoomRepository roomRepo){ this.roomRepo = roomRepo; }

    @GetMapping("/chat")
    public String chat(Model model, Principal principal){
        model.addAttribute("username", principal.getName());
        model.addAttribute("rooms", roomRepo.findAll());
        return "chat";
    }
}
