package com.inheritance;

public class CustomerSupportBot extends Chatbot {
	public CustomerSupportBot(int botId, String botName, String version,
            String developerName, String apiKey) {

super(botId, botName, version, developerName, apiKey);
}

@Override
public void generateResponse() {
	//super.generateResponse();
System.out.println("Customer Support Bot: How can I help you with your issue?");
}
}

