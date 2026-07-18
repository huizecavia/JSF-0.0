package org.matthijs.jsf00.view;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotNull;

import java.time.*;
import java.util.Date;

@Named
@RequestScoped
public class Validate {

    @NotNull(message="Je moet wel wat intikken")
    private Integer quantity;
    private String someStringOrInteger;
    private Integer someInteger;
    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSomeStringOrInteger() {
        return someStringOrInteger;
    }

    public void setSomeStringOrInteger(String someStringOrInteger) {
        this.someStringOrInteger = someStringOrInteger;
    }

    public Integer getSomeInteger() {
        return someInteger;
    }

    public void setSomeInteger(Integer someInteger) {
        this.someInteger = someInteger;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void submit() {
        System.out.println(quantity);
    }

}
