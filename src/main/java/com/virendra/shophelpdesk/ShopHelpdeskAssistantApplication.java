package com.virendra.shophelpdesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopHelpdeskAssistantApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopHelpdeskAssistantApplication.class, args);
	}
	
	//Leval 0 --------Testings

//	@Bean
//    CommandLineRunner testOpenAI(ChatClient.Builder builder) {
//
//        return args -> {
//
//            ChatClient chatClient = builder.build();
//
//            String response = chatClient.prompt()
//                    .user("Explain what is Gen AI an Agantic AI diffrence")
//                    .call()
//                    .content();
//
//            System.out.println("========== AI RESPONSE ==========");
//            System.out.println(response);
//            System.out.println("=================================");
//        };
//
//	}

}
