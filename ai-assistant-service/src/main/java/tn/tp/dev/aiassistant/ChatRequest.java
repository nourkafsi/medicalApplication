package tn.tp.dev.aiassistant;

// Corps de POST /assistant/chat : { "message": "j'ai mal a la poitrine..." }
public record ChatRequest(String message) {
}
