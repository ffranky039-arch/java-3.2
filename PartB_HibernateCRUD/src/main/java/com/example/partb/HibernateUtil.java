package com.example.partb;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
public class HibernateUtil {
    private static final SessionFactory sessionFactory = build();
    private static SessionFactory build() {
        try {
            Configuration cfg = new Configuration().configure();
            cfg.addAnnotatedClass(Student.class);
            return cfg.buildSessionFactory();
        } catch (Throwable ex) { throw new ExceptionInInitializerError(ex); }
    }
    public static SessionFactory getSessionFactory(){ return sessionFactory; }
    public static void shutdown(){ getSessionFactory().close(); }
}
