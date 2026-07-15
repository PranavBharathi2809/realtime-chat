package com.chatapp.realtime_chat.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sender;
    private String receiver;
    private String content;
    private LocalDateTime timestamp;
    
    @Column(name = "is_read")
    private boolean read = false;
    
    @PrePersist
    public void prePersist() {
        timestamp = LocalDateTime.now();
    }

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSender() {
		return sender;
	}
	public void setSender(String sender) {
		this.sender = sender;
	}
	public String getReceiver() {
		return receiver;
	}
	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	 public LocalDateTime getTimestamp() {
	        return timestamp;
	    }

	    public void setTimestamp(LocalDateTime timestamp) {
	        this.timestamp = timestamp;
	    }
	    
	    public boolean isRead() {
	        return read;
	    }


	    public void setRead(boolean read) {
	        this.read = read;
	    }
    
}
