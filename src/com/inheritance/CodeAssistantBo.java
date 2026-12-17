package com.inheritance;

public class CodeAssistantBo extends Chatbot{
	public CodeAssistantBo(int botId, String botName, String version,
            String developerName, String apiKey) {

super(botId, botName, version, developerName, apiKey);
}

@Override
public void generateResponse() {
	//super.generateResponse();
System.out.println("Code Assistant Bot: Here is the solution to your coding problem.");
}

}
