package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = cfg.buildSessionFactory();

       
        insertRecord(sessionFactory);

        
        deleteRecord(sessionFactory, 1);

        sessionFactory.close();
    }

    public static void insertRecord(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Library lib = new Library();
        lib.setName("Java Programming");
        lib.setDescription("Comprehensive guide to Java");
        lib.setDate(new Date());
        lib.setStatus("Available");
        lib.setAuthor("Herbert Schildt");
        lib.setGenre("Education");

        session.persist(lib);

        transaction.commit();
        System.out.println("Record inserted successfully with ID: " + lib.getId());
        session.close();
    }

    public static void deleteRecord(SessionFactory sessionFactory, int id) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Library lib = session.get(Library.class, id);
        if (lib != null) {
            session.remove(lib);
            transaction.commit();
            System.out.println("Record with ID " + id + " deleted successfully.");
        } else {
            System.out.println("Record with ID " + id + " not found.");
            transaction.rollback();
        }

        session.close();
        
        Library lib1 = new Library();
        lib1.setName("python Programming");
        lib1.setDescription("Comprehensive guide to python");
        lib1.setDate(new Date());
        lib1.setStatus(" Not Available");
        lib1.setAuthor("Herbert");
        lib1.setGenre("Fundamentails ");

        
        
            
    }
}
