package ht.fds.mbds.benkassou.tp1_benkassou;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named(value = "bb")
@RequestScoped
public class Bb {
    private String annee = "2026";
    private String role = "Rôle de l'API";
    private String question = "";
    private String response = "";
    private String conversation = "";

    public String getAnnee() {
        return annee;
    }

    public void setAnnee(String annee) {
        this.annee = annee;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public String getConversation() {
        return conversation;
    }

    public void setConversation(String conversation) {
        this.conversation = conversation;
    }
}