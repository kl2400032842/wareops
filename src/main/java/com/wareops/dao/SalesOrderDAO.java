package com.wareops.dao;

import com.wareops.entity.SalesOrder;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;

public class SalesOrderDAO {
    
    public void save(SalesOrder salesOrder) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.save(salesOrder);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public SalesOrder getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(SalesOrder.class, id);
        } finally {
            session.close();
        }
    }
    
    public List<SalesOrder> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from SalesOrder", SalesOrder.class).list();
        } finally {
            session.close();
        }
    }
    
    public void update(SalesOrder salesOrder) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.update(salesOrder);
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
            SalesOrder salesOrder = session.get(SalesOrder.class, id);
            if (salesOrder != null) {
                session.delete(salesOrder);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public List<SalesOrder> getOrdersByWarehouse(int warehouseId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<SalesOrder> query = session.createQuery(
                "from SalesOrder so where so.warehouseId = :warehouseId order by so.orderDate desc", 
                SalesOrder.class);
            query.setParameter("warehouseId", warehouseId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<SalesOrder> getOrdersByCustomer(int customerId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<SalesOrder> query = session.createQuery(
                "from SalesOrder so where so.customerId = :customerId order by so.orderDate desc", 
                SalesOrder.class);
            query.setParameter("customerId", customerId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<SalesOrder> getOrdersByStatus(String status) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<SalesOrder> query = session.createQuery(
                "from SalesOrder so where so.status = :status order by so.orderDate desc", 
                SalesOrder.class);
            query.setParameter("status", status);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<SalesOrder> getOrdersByDateRange(Date startDate, Date endDate) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<SalesOrder> query = session.createQuery(
                "from SalesOrder so where so.orderDate between :startDate and :endDate order by so.orderDate", 
                SalesOrder.class);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            return query.list();
        } finally {
            session.close();
        }
    }
}