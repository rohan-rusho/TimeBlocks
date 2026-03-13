package com.a0iupbtort2tt3o2.timeblocks.model;

public class TimeBlock {
    private int id;
    private String title;
    private String startTime;
    private String endTime;
    private String category;
    private boolean isCompleted;

    public TimeBlock(int id, String title, String startTime, String endTime, String category) {
        this.id = id;
        this.title = title;
        this.startTime = startTime;
        this.endTime = endTime;
        this.category = category;
        this.isCompleted = false;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getStartTime() { return startTime; }
    public String getEndTime() { return endTime; }
    public String getCategory() { return category; }
    public boolean isCompleted() { return isCompleted; }

    public void setCompleted(boolean completed) { isCompleted = completed; }
}
