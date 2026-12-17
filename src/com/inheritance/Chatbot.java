package com.inheritance;

public class Chatbot {
	private int botId;
    private String botName;
    private String version;
    private String developerName;
    private String apiKey;

    public Chatbot(int botId, String botName, String version,
                   String developerName, String apiKey) {

        this.botId = botId;
        this.botName = botName;
        this.version = version;
        this.developerName = developerName;
        this.apiKey = apiKey;
    }
    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public void displayDetails() {
        System.out.println("Bot ID: " + botId);
        System.out.println("Bot Name: " + botName);
        System.out.println("Version: " + version);
        System.out.println("Developer Name: " + developerName);
    }
    public void generateResponse() {
        System.out.println("Chatbot is generating a response");
    }
}

	
