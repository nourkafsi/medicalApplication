package tn.tp.dev.aiassistant;

import java.util.List;

// source : "AI:<fournisseur>" (reponse de l'IA), "LOCAL" (moteur de secours) ou "LOCAL_SAFETY" (urgence detectee)
public record ChatResponse(String reply, String specialty, String urgency, String source,
                           List<Suggestion> suggestions, String disclaimer) {
}
