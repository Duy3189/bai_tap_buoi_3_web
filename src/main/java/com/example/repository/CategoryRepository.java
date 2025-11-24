package com.example.repository;

import com.example.model.Category;
import com.example.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class CategoryRepository {
    private EntityManagerFactory emf;
    private EntityManager em;
    
    public CategoryRepository() {
        emf = Persistence.createEntityManagerFactory("categoryPU");
        em = emf.createEntityManager();
    }
    
    public List<Category> findAll() {
        TypedQuery<Category> query = em.createQuery(
            "SELECT c FROM Category c ORDER BY c.createdAt DESC", Category.class
        );
        return query.getResultList();
    }
    
    public List<Category> findByUserId(Long userId) {
        TypedQuery<Category> query = em.createQuery(
            "SELECT c FROM Category c WHERE c.user.id = :userId ORDER BY c.createdAt DESC", 
            Category.class
        );
        query.setParameter("userId", userId);
        return query.getResultList();
    }
    
    public Category findById(Long id) {
        return em.find(Category.class, id);
    }
    
    public void save(Category category) {
        em.getTransaction().begin();
        if (category.getId() == null) {
            em.persist(category);
        } else {
            em.merge(category);
        }
        em.getTransaction().commit();
    }
    
    public void delete(Long id) {
        em.getTransaction().begin();
        Category category = em.find(Category.class, id);
        if (category != null) {
            em.remove(category);
        }
        em.getTransaction().commit();
    }
    
    public boolean isOwner(Long categoryId, Long userId) {
        try {
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(c) FROM Category c WHERE c.id = :categoryId AND c.user.id = :userId", 
                Long.class
            );
            query.setParameter("categoryId", categoryId);
            query.setParameter("userId", userId);
            return query.getSingleResult() > 0;
        } catch (Exception e) {
            return false;
        }
    }
    
    public void close() {
        if (em != null && em.isOpen()) {
            em.close();
        }
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}