package com.wareops.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

import com.wareops.entity.*;

public class HibernateUtil {
    private static SessionFactory sessionFactory;
    
    static {
        try {
            // Build the SessionFactory from hibernate.cfg.xml
            sessionFactory = buildSessionFactory();
            System.out.println("Hibernate SessionFactory created successfully.");
        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed: " + ex);
            ex.printStackTrace();
            throw new ExceptionInInitializerError(ex);
        }
    }
    
    // Method 1: SIMPLE METHOD - Using Configuration (Recommended for beginners)
    private static SessionFactory buildSessionFactory() {
        try {
            // Create configuration from hibernate.cfg.xml
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");
            
            // Add ALL entity classes
            configuration.addAnnotatedClass(Warehouse.class);
            configuration.addAnnotatedClass(Supplier.class);
            configuration.addAnnotatedClass(Customer.class);
            configuration.addAnnotatedClass(Product.class);
            configuration.addAnnotatedClass(Bin.class);
            configuration.addAnnotatedClass(PurchaseReceipt.class);
            configuration.addAnnotatedClass(PurchaseItem.class);
            configuration.addAnnotatedClass(StockLedger.class);
            configuration.addAnnotatedClass(SalesOrder.class);
            configuration.addAnnotatedClass(OrderItem.class);
            configuration.addAnnotatedClass(Dispatch.class);
            configuration.addAnnotatedClass(ReturnLog.class);
            
            return configuration.buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Failed to create SessionFactory using Configuration: " + ex);
            ex.printStackTrace();
            
            // Try alternative method if Configuration fails
            return buildSessionFactoryAlternative();
        }
    }
    
    // Method 2: Alternative using MetadataSources (if Configuration method fails)
    private static SessionFactory buildSessionFactoryAlternative() {
        StandardServiceRegistry registry = null;
        try {
            // Create registry
            registry = new StandardServiceRegistryBuilder()
                    .configure("hibernate.cfg.xml")
                    .build();
            
            // Create MetadataSources
            MetadataSources sources = new MetadataSources(registry);
            
            // Add ALL entity classes
            sources.addAnnotatedClass(Warehouse.class);
            sources.addAnnotatedClass(Supplier.class);
            sources.addAnnotatedClass(Customer.class);
            sources.addAnnotatedClass(Product.class);
            sources.addAnnotatedClass(Bin.class);
            sources.addAnnotatedClass(PurchaseReceipt.class);
            sources.addAnnotatedClass(PurchaseItem.class);
            sources.addAnnotatedClass(StockLedger.class);
            sources.addAnnotatedClass(SalesOrder.class);
            sources.addAnnotatedClass(OrderItem.class);
            sources.addAnnotatedClass(Dispatch.class);
            sources.addAnnotatedClass(ReturnLog.class);
            
            // Create Metadata
            Metadata metadata = sources.getMetadataBuilder().build();
            
            // Create SessionFactory
            return metadata.getSessionFactoryBuilder().build();
            
        } catch (Throwable ex) {
            System.err.println("Failed to create SessionFactory using MetadataSources: " + ex);
            ex.printStackTrace();
            
            // Destroy registry if it was created
            if (registry != null) {
                StandardServiceRegistryBuilder.destroy(registry);
            }
            
            throw new ExceptionInInitializerError(ex);
        }
    }
    
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
    
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("Hibernate SessionFactory closed.");
        }
    }
    
    // Utility method to open a new session
    public static org.hibernate.Session openSession() {
        return getSessionFactory().openSession();
    }
    
    // Check if SessionFactory is open
    public static boolean isSessionFactoryOpen() {
        return sessionFactory != null && !sessionFactory.isClosed();
    }
}