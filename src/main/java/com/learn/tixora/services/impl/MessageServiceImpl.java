package com.learn.tixora.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.tixora.dtos.MessageDto;
import com.learn.tixora.entities.Message;
import com.learn.tixora.repositories.MessageRepository;
import com.learn.tixora.services.MessageService;

@Service
public class MessageServiceImpl implements MessageService{

	@Autowired
	private MessageRepository messageRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public MessageDto addMessage(MessageDto messageDto) {
		Message message = modelMapper.map(messageDto, Message.class);
		Message savedMessage = messageRepository.save(message);
		
		return modelMapper.map(savedMessage, MessageDto.class);
	}

	@Override
	public List<MessageDto> getAllMessage() {
		List<Message> messages = messageRepository.findAll();
		return messages.stream().map(m->modelMapper.map(m, MessageDto.class)).toList();
	}

	@Override
	public void deleteMessageById(Integer id) {
		Message message = messageRepository.findById(id).orElseThrow(()->new RuntimeException("Id not found"));
		messageRepository.delete(message);
	}

}
