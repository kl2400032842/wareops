package com.wareops.dao;

import com.wareops.entity.PurchaseReceipt;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;

public class PurchaseReceiptDAO {
    
    public void save(PurchaseReceipt purchaseReceipt) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.save(purchaseReceipt);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public PurchaseReceipt getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(PurchaseReceipt.class, id);
        } finally {
            session.close();
        }
    }
    
    public List<PurchaseReceipt> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from PurchaseReceipt", PurchaseReceipt.class).list();
        } finally {
            session.close();
        }
    }
    
    public void update(PurchaseReceipt purchaseReceipt) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.update(purchaseReceipt);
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
            PurchaseReceipt purchaseReceipt = session.get(PurchaseReceipt.class, id);
            if (purchaseReceipt != null) {
                session.delete(purchaseReceipt);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public List<PurchaseReceipt> getReceiptsByWarehouse(int warehouseId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<PurchaseReceipt> query = session.createQuery(
                "from PurchaseReceipt pr where pr.warehouseId = :warehouseId", PurchaseReceipt.class);
            query.setParameter("warehouseId", warehouseId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<PurchaseReceipt> getReceiptsBySupplier(int supplierId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<PurchaseReceipt> query = session.createQuery(
                "from PurchaseReceipt pr where pr.supplierId = :supplierId", PurchaseReceipt.class);
            query.setParameter("supplierId", supplierId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<PurchaseReceipt> getReceiptsByDateRange(Date startDate, Date endDate) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<PurchaseReceipt> query = session.createQuery(
                "from PurchaseReceipt pr where pr.receiptDate between :startDate and :endDate", 
                PurchaseReceipt.class);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            return query.list();
        } finally {
            session.close();
        }
    }
}