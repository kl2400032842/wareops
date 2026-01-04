package com.wareops.dao;

import com.wareops.entity.Bin;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class BinDAO {
    
    public void save(Bin bin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.save(bin);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public Bin getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Bin.class, id);
        } finally {
            session.close();
        }
    }
    
    public List<Bin> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Bin", Bin.class).list();
        } finally {
            session.close();
        }
    }
    
    public void update(Bin bin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.update(bin);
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
            Bin bin = session.get(Bin.class, id);
            if (bin != null) {
                session.delete(bin);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public List<Bin> getBinsByWarehouse(int warehouseId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Bin> query = session.createQuery(
                "from Bin b where b.warehouseId = :warehouseId", Bin.class);
            query.setParameter("warehouseId", warehouseId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public List<Bin> getAvailableBins(int warehouseId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Bin> query = session.createQuery(
                "from Bin b where b.warehouseId = :warehouseId and b.status = 'AVAILABLE'", Bin.class);
            query.setParameter("warehouseId", warehouseId);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public Bin getBinByCode(int warehouseId, String code) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Bin> query = session.createQuery(
                "from Bin b where b.warehouseId = :warehouseId and b.code = :code", Bin.class);
            query.setParameter("warehouseId", warehouseId);
            query.setParameter("code", code);
            return query.uniqueResult();
        } finally {
            session.close();
        }
    }
}