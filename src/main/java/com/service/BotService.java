package com.service;

public class BotService {
	public String getReply(String message) {
		message =message.toLowerCase();
		if(message.contains("hi")||message.contains("hello")) {
			return "Hello 👋 how can I help you?";
		}
		if(message.contains("price")) {
			return "Please visit our pricing page.";
		}
		if(message.contains("time")) {
			return "Current system time is : "+java.time.LocalTime.now();
		}
		if(message.contains("bye")) {
			return "Goodbye ! Have a great day 😊";
		}
		return "Sorry, I didn't understand that.";
	}

}
