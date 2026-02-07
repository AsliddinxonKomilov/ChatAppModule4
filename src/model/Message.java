package model;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.UUID;

public class Message implements Serializable {
    private UUID id;
    private String senderEmail;
    private String content;
    private LocalTime localTime;

    public Message(UUID id, String senderEmail, String content, LocalTime localTime) {
        this.id = id;
        this.senderEmail = senderEmail;
        this.content = content;
        this.localTime = localTime;
    }


    public UUID getId() {
        return id;
    }

    public String getSenderEmail() {
        return senderEmail;
    }

    public String getContent() {
        return content;
    }

    public LocalTime getLocalTime() {
        return localTime;
    }

    @Override
    public String toString() {
        return "Message{" +
                "id=" + id +
                ", senderEmail='" + senderEmail + '\'' +
                ", content='" + content + '\'' +
                ", localTime=" + localTime +
                '}';
    }
}
