package com.NIRDA.Knowledge.Models;

import com.NIRDA.Knowledge.Models.enums.MessageType;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "communications")
public class Communication {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    @Column(name = "communication_id", updatable = false, nullable = false)
    private UUID communicationId;

    @ManyToOne
    @JoinColumn(name = "sender_id")
    private User sender;


    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private User receiver;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @Enumerated(EnumType.STRING)
    private MessageType messageType;

    @Column(length = 1000)
    private String content;

    @CreationTimestamp
    private LocalDateTime sentDate;
    private Boolean readStatus;


    public Communication() {
    }

    public Communication(User sender, User receiver, Project project, MessageType messageType, String content, LocalDateTime sentDate, Boolean readStatus) {
        this.sender = sender;
        this.receiver = receiver;
        this.project = project;
        this.messageType = messageType;
        this.content = content;
        this.sentDate = sentDate;
        this.readStatus = readStatus;
    }

    public UUID getCommunicationId() {
        return communicationId;
    }

    public void setCommunicationId(UUID communicationId) {
        this.communicationId = communicationId;
    }

    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public User getReceiver() {
        return receiver;
    }

    public void setReceiver(User receiver) {
        this.receiver = receiver;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public MessageType getMessageType() {
        return messageType;
    }

    public void setMessageType(MessageType messageType) {
        this.messageType = messageType;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getSentDate() {
        return sentDate;
    }

    public void setSentDate(LocalDateTime sentDate) {
        this.sentDate = sentDate;
    }

    public Boolean getReadStatus() {
        return readStatus;
    }

    public void setReadStatus(Boolean readStatus) {
        this.readStatus = readStatus;
    }
}
