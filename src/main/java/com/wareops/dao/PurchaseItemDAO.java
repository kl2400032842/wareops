package com.wareops.dao;

import com.wareops.entity.PurchaseItem;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class PurchaseItemDAO {
    
    public void save(PurchaseItem purchaseItem) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.save(purchaseItem);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public PurchaseItem getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(PurchaseItem.class, id);
        } finally {
            session.close();
        }
    }
    
    public List<PurchaseItem> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from PurchaseItem", PurchaseItem.class).list();
        } finally {
            session.close();
        }
    }
    
    public void update(PurchaseItem purchaseItem) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.update(purchaseItem);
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
            PurchaseItem purchaseItem = session.get(PurchaseItem.class, id);
            if (purchaseItem != null) {
                session.delete(purchaseItem);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public List<PurchaseItem> getItemsByReceipt(int receiptId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<PurchaseItem> query = session.createQuery(
                "from PurchaseItem pi where pi.receiptId = :receiptId", PurchaseItem.class);
            query.setParameter("receiptId", receiptId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<PurchaseItem> getItemsByProduct(int productId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<PurchaseItem> query = session.createQuery(
                "from PurchaseItem pi where pi.productId = :productId", PurchaseItem.class);
            query.setParameter("productId", productId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public double getTotalQuantityByProduct(int productId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Double> query = session.createQuery(
                "select sum(pi.qty) from PurchaseItem pi where pi.productId = :productId", Double.class);
            query.setParameter("productId", productId);
            Double result = query.uniqueResult();
            return result != null ? result : 0.0;
        } finally {
            session.close();
        }
    }
}