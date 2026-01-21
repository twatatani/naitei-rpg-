package com.example.naitei.config.dto;

public class OpenChestResponseDto {
    private boolean opened;
    private boolean gotKey;
    private String message;

    public OpenChestResponseDto(boolean opened, boolean gotKey, String message) {
        this.opened = opened;
        this.gotKey = gotKey;
        this.message = message;
    }

    public boolean isOpened() { return opened; }
    public boolean isGotKey() { return gotKey; }
    public String getMessage() { return message; }
}
