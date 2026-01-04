package com.wareops.dao;

import com.wareops.entity.StockLedger;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;

public class StockLedgerDAO {
    
    public void save(StockLedger stockLedger) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.save(stockLedger);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public StockLedger getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(StockLedger.class, id);
        } finally {
            session.close();
        }
    }
    
    public List<StockLedger> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from StockLedger", StockLedger.class).list();
        } finally {
            session.close();
        }
    }
    
    public void update(StockLedger stockLedger) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.update(stockLedger);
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
            StockLedger stockLedger = session.get(StockLedger.class, id);
            if (stockLedger != null) {
                session.delete(stockLedger);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public List<StockLedger> getLedgerByWarehouse(int warehouseId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<StockLedger> query = session.createQuery(
                "from StockLedger sl where sl.warehouseId = :warehouseId order by sl.movementDate desc", 
                StockLedger.class);
            query.setParameter("warehouseId", warehouseId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<StockLedger> getLedgerByProduct(int productId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<StockLedger> query = session.createQuery(
                "from StockLedger sl where sl.productId = :productId order by sl.movementDate desc", 
                StockLedger.class);
            query.setParameter("productId", productId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<StockLedger> getLedgerByDateRange(Date startDate, Date endDate) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<StockLedger> query = session.createQuery(
                "from StockLedger sl where sl.movementDate between :startDate and :endDate order by sl.movementDate", 
                StockLedger.class);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public int getCurrentStock(int warehouseId, int productId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Integer> query = session.createQuery(
                "select sum(case when sl.movementType='IN' then sl.qty else -sl.qty end) " +
                "from StockLedger sl where sl.warehouseId = :warehouseId and sl.productId = :productId", 
                Integer.class);
            query.setParameter("warehouseId", warehouseId);
            query.setParameter("productId", productId);
            Integer result = query.uniqueResult();
            return result != null ? result : 0;
        } finally {
            session.close();
        }
    }
}
