package com.newgen.customerPortal.entity;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "LMSCP_Notification")
public class Notification {

    @Id
    @Column(name = "Notification_ID")
    private String notificationId;

    @Column(name = "Customer_ID", nullable = false)
    private String customerId;

    @Column(name = "[Type]")
    private String type;

    @Column(name = "Message")
    private String message;

    @Column(name = "[Read]")
    private String read;

    public String getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRead() {
        return read;
    }

    public void setRead(String read) {
        this.read = read;
    }

    
    
}
