package com.harsh.expensetracker.dto;

import java.util.List;

public class GeminiRequest {

    private List<Content> contents;

    public GeminiRequest(String prompt) {
        Part part = new Part();
        part.setText(prompt);

        Content content = new Content();
        content.setParts(List.of(part));

        this.contents = List.of(content);
    }

    public List<Content> getContents() { return contents; }

    public static class Content {
        private List<Part> parts;
        public List<Part> getParts() { return parts; }
        public void setParts(List<Part> parts) { this.parts = parts; }
    }

    public static class Part {
        private String text;
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
    }
}