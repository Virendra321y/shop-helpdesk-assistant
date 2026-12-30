package com.virendra.ai.rag.service;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(
        name = "shop.helpdesk.ingestion.enabled",
        havingValue = "true",
        matchIfMissing = false
)
public class DocumentIngestionService implements ApplicationRunner {

@Autowired
private VectorStore vectorStore;

@Value("classpath:documents/return-policy.txt")
private Resource policyDocument;

@Override
public void run(ApplicationArguments args) {

// Step 1: Read document
TextReader textReader = new TextReader(policyDocument);

List<Document> documents = textReader.read();

// Step 2: Split document into chunks
TokenTextSplitter splitter = TokenTextSplitter.builder().build();

List<Document> chunks = splitter.apply(documents);

// Step 3: Generate embeddings and store them
vectorStore.add(chunks);

System.out.println("RAG documents loaded successfully: " + chunks.size());
}
}
