package com.example.partc;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.transaction.PlatformTransactionManager;
public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        SessionFactory sf = ctx.getBean(SessionFactory.class);
        // create two accounts using a session and transaction
        Session s = sf.openSession();
        s.getTransaction().begin();
        Account a1 = new Account("Alice", 1000);
        Account a2 = new Account("Bob", 500);
        s.save(a1); s.save(a2);
        s.getTransaction().commit();
        s.close();
        System.out.println("Before transfer:"); 
        s = sf.openSession();
        System.out.println(s.get(Account.class, a1.getId()));
        System.out.println(s.get(Account.class, a2.getId()));
        s.close();
        BankService bank = ctx.getBean(BankService.class);
        try {
            bank.transfer(a1.getId(), a2.getId(), 300);
        } catch (Exception e){ System.out.println("Transfer failed: " + e.getMessage()); }
        System.out.println("After transfer:"); 
        s = sf.openSession();
        System.out.println(s.get(Account.class, a1.getId()));
        System.out.println(s.get(Account.class, a2.getId()));
        s.close();
        ctx.close();
    }
}
