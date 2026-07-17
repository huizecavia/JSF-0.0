package org.matthijs.jsf00.view;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named
@RequestScoped
public class Conversion {

    private Integer text;

    public void submit() {
        System.out.println("Let op, je mag alleen numerieke invoer doen");
        System.out.println("text: " + text);
    }

    public Integer getText() {
        return text;
    }
    public void setText(Integer text) {
        this.text = text;
    }

}
