package com.example.partb;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
public class MainCRUD {
    public static void main(String[] args) {
        // Create
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Student st1 = new Student("Alice", 20);
        Student st2 = new Student("Bob", 22);
        s.save(st1); s.save(st2);
        tx.commit(); s.close();
        // Read
        s = HibernateUtil.getSessionFactory().openSession();
        List<Student> list = s.createQuery("from Student", Student.class).list();
        System.out.println("All Students: " + list);
        s.close();
        // Update
        s = HibernateUtil.getSessionFactory().openSession();
        tx = s.beginTransaction();
        Student toUpdate = s.get(Student.class, st1.getId());
        toUpdate.setAge(21);
        s.update(toUpdate);
        tx.commit(); s.close();
        // Delete
        s = HibernateUtil.getSessionFactory().openSession();
        tx = s.beginTransaction();
        Student toDelete = s.get(Student.class, st2.getId());
        s.delete(toDelete);
        tx.commit(); s.close();
        // Final Read
        s = HibernateUtil.getSessionFactory().openSession();
        list = s.createQuery("from Student", Student.class).list();
        System.out.println("After operations: " + list);
        s.close();
        HibernateUtil.shutdown();
    }
}
