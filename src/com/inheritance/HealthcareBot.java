package com.inheritance;

public class HealthcareBot extends Chatbot{
	 public HealthcareBot(int botId, String botName, String version,
             String developerName, String apiKey)
	 {
		 super(botId, botName, version, developerName, apiKey);
	 }
	 @Override
	 public void generateResponse() {
		 //super.generateResponse();
		 System.out.println("Healthcare Bot: I can provide general health information.");
		 }
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Chatbot c=new Chatbot(101, "SupportBot", "1.0", "Ravi", "KEY101");
		c.generateResponse();
		c.displayDetails();
		Chatbot c1= new CodeAssistantBo(102, "CodeBot", "2.0", "Priya", "KEY102");
	    c1.displayDetails();
	    c1.generateResponse();
	    Chatbot c2= new HealthcareBot(103, "HealthBot", "3.0", "Ram", "KEY103");
	    c2.displayDetails();
	    c2.generateResponse();
	    }
		

	}


