package com.meliphar.QuanLyKho.audit;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

@Component
public class EntityManagerProvider {
    private static EntityManager em;

    @PersistenceContext
    public void setEm(EntityManager entityManager) {
        em = entityManager;
    }

    public static EntityManager get() {
        return em;
    }
}
