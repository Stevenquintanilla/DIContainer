package org.example.services;

public class EmailService  implements MessageService{

    @Override
    public String getMessage() {
        return "Hello from Email!";
    }
}
