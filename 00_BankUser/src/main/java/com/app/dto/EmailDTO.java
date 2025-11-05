package com.app.dto;


import org.springframework.context.annotation.Description;

import java.util.List;

@Description(value = "EmailDTO DTO class.")
public class EmailDTO {


    private String subject;
    private String body;
    private String attachmentPath;


  
   
    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }


	public String getAttachmentPath() {
        return attachmentPath;
    }

    public void setAttachmentPath(String attachmentPath) {
        this.attachmentPath = attachmentPath;
    }

}

