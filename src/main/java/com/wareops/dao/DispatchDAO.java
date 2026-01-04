package com.wareops.dao;

import com.wareops.entity.Dispatch;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;

public class DispatchDAO {
    
    public void save(Dispatch dispatch) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.save(dispatch);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public Dispatch getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Dispatch.class, id);
        } finally {
            session.close();
        }
    }
    
    public List<Dispatch> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Dispatch", Dispatch.class).list();
        } finally {
            session.close();
        }
    }
    
    public void update(Dispatch dispatch) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.update(dispatch);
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
            Dispatch dispatch = session.get(Dispatch.class, id);
            if (dispatch != null) {
                session.delete(dispatch);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public Dispatch getDispatchByOrder(int orderId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Dispatch> query = session.createQuery(
                "from Dispatch d where d.orderId = :orderId", Dispatch.class);
            query.setParameter("orderId", orderId);
            return query.uniqueResult();
        } finally {
            session.close();
        }
    }
    
    public List<Dispatch> getDispatchesByWarehouse(int warehouseId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Dispatch> query = session.createQuery(
                "from Dispatch d where d.warehouseId = :warehouseId order by d.dispatchDate desc", 
                Dispatch.class);
            query.setParameter("warehouseId", warehouseId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<Dispatch> getDispatchesByStatus(String status) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Dispatch> query = session.createQuery(
                "from Dispatch d where d.status = :status order by d.dispatchDate desc", 
                Dispatch.class);
            query.setParameter("status", status);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<Dispatch> getDispatchesByDateRange(Date startDate, Date endDate) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Dispatch> query = session.createQuery(
                "from Dispatch d where d.dispatchDate between :startDate and :endDate order by d.dispatchDate", 
                Dispatch.class);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<Dispatch> getPendingDeliveries() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Dispatch> query = session.createQuery(
                "from Dispatch d where d.status = 'IN_TRANSIT' and d.deliveredDate is null", 
                Dispatch.class);
            return query.list();
        } finally {
            session.close();
        }
    }
}