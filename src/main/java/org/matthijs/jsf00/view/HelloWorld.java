package org.matthijs.jsf00.view;

import java.util.ArrayList;
import java.util.List;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.matthijs.jsf00.model.Message;
import org.matthijs.jsf00.service.MessageService;

@Named @RequestScoped
public class HelloWorld {
    private Message message = new Message();
    private List<Message> messages;
    @Inject
    private MessageService messageService;
    @PostConstruct
    public void init() {


        messages = messageService.list();
    }
    public void submit() {
        messageService.create(message);
        messages = new ArrayList<>(messageService.list());
        message = new Message(); // optional: clear the form
    }
    public Message getMessage() {
        return message;
    }
    public List<Message> getMessages() {
        return messages;
    }
}