package com.wareops.dao;

import com.wareops.entity.OrderItem;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class OrderItemDAO {
    
    public void save(OrderItem orderItem) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.save(orderItem);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public OrderItem getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(OrderItem.class, id);
        } finally {
            session.close();
        }
    }
    
    public List<OrderItem> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from OrderItem", OrderItem.class).list();
        } finally {
            session.close();
        }
    }
    
    public void update(OrderItem orderItem) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.update(orderItem);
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
            OrderItem orderItem = session.get(OrderItem.class, id);
            if (orderItem != null) {
                session.delete(orderItem);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public List<OrderItem> getItemsByOrder(int orderId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<OrderItem> query = session.createQuery(
                "from OrderItem oi where oi.orderId = :orderId", OrderItem.class);
            query.setParameter("orderId", orderId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<OrderItem> getItemsByProduct(int productId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<OrderItem> query = session.createQuery(
                "from OrderItem oi where oi.productId = :productId", OrderItem.class);
            query.setParameter("productId", productId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public double getOrderTotal(int orderId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Double> query = session.createQuery(
                "select sum(oi.qty * oi.sellingPrice) from OrderItem oi where oi.orderId = :orderId", 
                Double.class);
            query.setParameter("orderId", orderId);
            Double result = query.uniqueResult();
            return result != null ? result : 0.0;
        } finally {
            session.close();
        }
    }
    
    public int getTotalQuantityByProduct(int productId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Integer> query = session.createQuery(
                "select sum(oi.qty) from OrderItem oi where oi.productId = :productId", 
                Integer.class);
            query.setParameter("productId", productId);
            Integer result = query.uniqueResult();
            return result != null ? result : 0;
        } finally {
            session.close();
        }
    }
}