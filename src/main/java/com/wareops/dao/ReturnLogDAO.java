package com.wareops.dao;

import com.wareops.entity.ReturnLog;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;

public class ReturnLogDAO {
    
    public void save(ReturnLog returnLog) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.save(returnLog);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public ReturnLog getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(ReturnLog.class, id);
        } finally {
            session.close();
        }
    }
    
    public List<ReturnLog> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from ReturnLog", ReturnLog.class).list();
        } finally {
            session.close();
        }
    }
    
    public void update(ReturnLog returnLog) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.update(returnLog);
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
            ReturnLog returnLog = session.get(ReturnLog.class, id);
            if (returnLog != null) {
                session.delete(returnLog);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public List<ReturnLog> getReturnsByWarehouse(int warehouseId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<ReturnLog> query = session.createQuery(
                "from ReturnLog r where r.warehouseId = :warehouseId order by r.returnDate desc", 
                ReturnLog.class);
            query.setParameter("warehouseId", warehouseId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<ReturnLog> getReturnsByOrder(int orderId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<ReturnLog> query = session.createQuery(
                "from ReturnLog r where r.orderId = :orderId order by r.returnDate desc", 
                ReturnLog.class);
            query.setParameter("orderId", orderId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<ReturnLog> getReturnsByProduct(int productId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<ReturnLog> query = session.createQuery(
                "from ReturnLog r where r.productId = :productId order by r.returnDate desc", 
                ReturnLog.class);
            query.setParameter("productId", productId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<ReturnLog> getReturnsByStatus(String status) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<ReturnLog> query = session.createQuery(
                "from ReturnLog r where r.status = :status order by r.returnDate desc", 
                ReturnLog.class);
            query.setParameter("status", status);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<ReturnLog> getReturnsByDateRange(Date startDate, Date endDate) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<ReturnLog> query = session.createQuery(
                "from ReturnLog r where r.returnDate between :startDate and :endDate order by r.returnDate", 
                ReturnLog.class);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public double getTotalRefundAmount(Date startDate, Date endDate) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Double> query = session.createQuery(
                "select sum(r.refundAmount) from ReturnLog r where r.returnDate between :startDate and :endDate", 
                Double.class);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            Double result = query.uniqueResult();
            return result != null ? result : 0.0;
        } finally {
            session.close();
        }
    }
}