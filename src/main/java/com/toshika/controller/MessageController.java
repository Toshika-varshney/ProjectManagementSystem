package com.toshika.controller;

import com.toshika.modal.Chat;
import com.toshika.modal.Message;
import com.toshika.service.MessageService;
import com.toshika.service.ProjectService;
import com.toshika.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.toshika.request.CreateMessageRequest;
import com.toshika.modal.User;

import java.util.List;

@RestController
@RequestMapping("/api/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @Autowired
    private UserService userService;

    @Autowired
    private ProjectService projectService;

    @PostMapping("/send")
    public ResponseEntity<Message> sendMessage(@RequestBody CreateMessageRequest request)
                                throws Exception{
        User user=userService.findUserById(request.getSenderId());
        Chat chat =projectService.getProjectById(request.getProjectId()).getChat();
        if(chat==null) throw new Exception("chat not found");
        Message sentMessage = messageService.sendMessage(request.getSenderId(),request.getProjectId(),request.getContent());
        return ResponseEntity.ok(sentMessage);

    }

    @GetMapping("/chat/{projectId}")
    public ResponseEntity<List<Message>> getMessageByChatId(@PathVariable Long projectId)
                                    throws Exception{
        List<Message> messages=messageService.getMessageByProjectId(projectId);
        return ResponseEntity.ok(messages);
    }
}
