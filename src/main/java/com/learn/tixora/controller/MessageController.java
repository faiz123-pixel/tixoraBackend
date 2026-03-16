package com.learn.tixora.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.tixora.dtos.MessageDto;
import com.learn.tixora.services.MessageService;

@RestController
@RequestMapping("/message")
@CrossOrigin
public class MessageController {
	
	@Autowired
	private MessageService messageService;

	@PostMapping
	public ResponseEntity<MessageDto> addMessage(@RequestBody MessageDto messageDto){
		MessageDto savedMessage = messageService.addMessage(messageDto);
		return new ResponseEntity<MessageDto>(savedMessage, HttpStatus.CREATED);
		
	}
	
	@GetMapping
	public ResponseEntity<List<MessageDto>> getAllMessages()
	{
		return ResponseEntity.ok(messageService.getAllMessage());
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, String>> deleteMessage(@PathVariable Integer id)
	{
		
		messageService.deleteMessageById(id);
		Map<String, String> response = new HashMap<>();
        response.put("message", "Booking deleted successfully");
        response.put("status", "success");

        return ResponseEntity.ok(response);
		
	}
	
}
