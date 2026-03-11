package com.learn.tixora.services;

import java.util.List;

import com.learn.tixora.dtos.MessageDto;

public interface MessageService {
	
	MessageDto addMessage(MessageDto messageDto);
	List<MessageDto> getAllMessage();
	void deleteMessageById(Integer id);

}
