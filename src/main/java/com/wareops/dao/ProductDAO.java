package com.wareops.dao;

import com.wareops.entity.Product;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class ProductDAO {
    
    public void save(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.save(product);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public Product getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Product.class, id);
        } finally {
            session.close();
        }
    }
    
    public List<Product> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Product", Product.class).list();
        } finally {
            session.close();
        }
    }
    
    public void update(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.update(product);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            Product product = session.get(Product.class, id);
            if (product != null) {
                session.delete(product);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public List<Product> getActiveProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Product> query = session.createQuery(
                "from Product p where p.status = 'ACTIVE'", Product.class);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public Product getBySku(String sku) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Product> query = session.createQuery(
                "from Product p where p.sku = :sku", Product.class);
            query.setParameter("sku", sku);
            return query.uniqueResult();
        } finally {
            session.close();
        }
    }
    
    public List<Product> getProductsByCategory(String category) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Product> query = session.createQuery(
                "from Product p where p.category = :category", Product.class);
            query.setParameter("category", category);
            return query.list();
        } finally {
            session.close();
        }
    }
}