package com.Bank.Service;

import org.springframework.stereotype.Service;

@Service
public interface EmailNotificationService {
	
	
	public void SendNotification(String to, String subject, String message); 

}
