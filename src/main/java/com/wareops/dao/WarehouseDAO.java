package com.wareops.dao;

import com.wareops.entity.Warehouse;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class WarehouseDAO {
    
    public void save(Warehouse warehouse) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.save(warehouse);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public Warehouse getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Warehouse.class, id);
        } finally {
            session.close();
        }
    }
    
    public List<Warehouse> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Warehouse", Warehouse.class).list();
        } finally {
            session.close();
        }
    }
    
    public void update(Warehouse warehouse) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            session.update(warehouse);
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
            Warehouse warehouse = session.get(Warehouse.class, id);
            if (warehouse != null) {
                session.delete(warehouse);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public List<Warehouse> getActiveWarehouses() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Warehouse> query = session.createQuery(
                "from Warehouse w where w.status = 'ACTIVE'", Warehouse.class);
            return query.list();
        } finally {
            session.close();
        }
    }
}