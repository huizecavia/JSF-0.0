package org.matthijs.jsf00.service;

import java.util.List;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.matthijs.jsf00.model.Message;

@Stateless
public class MessageService {
    @PersistenceContext
    private EntityManager entityManager;
    public void create(Message message) {
        entityManager.persist(message);
    }
    public List<Message> list() {
        return entityManager
                .createQuery("SELECT m FROM Message m", Message.class)
                .getResultList();
    }
}