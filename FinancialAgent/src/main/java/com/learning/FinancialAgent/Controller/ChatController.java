package com.learning.FinancialAgent.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RestController;

import com.learning.FinancialAgent.Dto.AskRequest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(@GoogleAiChatClient ChatClient.Builder chatClient,
            PgVectorStore pgVectorStore) {
        QuestionAnswerAdvisor advisor = QuestionAnswerAdvisor.builder(pgVectorStore)
                .searchRequest(SearchRequest.builder().topK(10).build())
                .build();

        this.chatClient = chatClient
                .defaultAdvisors(advisor)
                .build();
    }

    @GetMapping("/ask")
    public String chat() {
        return chatClient.prompt()
                .user("what are the key themes for october?")
                .call()
                .content();
    }

    @PostMapping("/ask")
    public String askQuestion(@RequestBody AskRequest entity) {
        return chatClient.prompt()
                .user(entity.getQuestion())
                .call()
                .content();
    }

}
