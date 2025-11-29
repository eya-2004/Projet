package com.example.demo.dto;

import java.util.List;

public class EmailRequest {
    private String to;
    private String subject;
    private String clientName;
    private List<CallerInfo> callersList;
    private String format;

    // Getters et Setters
    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public List<CallerInfo> getCallersList() {
        return callersList;
    }

    public void setCallersList(List<CallerInfo> callersList) {
        this.callersList = callersList;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    // Classe interne pour les infos des appelants
    public static class CallerInfo {
        private String numeroAppelant;
        private String numeroAppelee;
        private String dateAppel;
        private int duree;
        private String typeAppel;

        // Getters et Setters
        public String getNumeroAppelant() {
            return numeroAppelant;
        }

        public void setNumeroAppelant(String numeroAppelant) {
            this.numeroAppelant = numeroAppelant;
        }

        public String getNumeroAppelee() {
            return numeroAppelee;
        }

        public void setNumeroAppelee(String numeroAppelee) {
            this.numeroAppelee = numeroAppelee;
        }

        public String getDateAppel() {
            return dateAppel;
        }

        public void setDateAppel(String dateAppel) {
            this.dateAppel = dateAppel;
        }

        public int getDuree() {
            return duree;
        }

        public void setDuree(int duree) {
            this.duree = duree;
        }

        public String getTypeAppel() {
            return typeAppel;
        }

        public void setTypeAppel(String typeAppel) {
            this.typeAppel = typeAppel;
        }
    }
}