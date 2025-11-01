package com.example.partc;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;
@Repository
public class AccountDAO {
    @Resource
    private SessionFactory sessionFactory;
    public void save(Account a){ sessionFactory.getCurrentSession().save(a); }
    public Account find(Long id){ return sessionFactory.getCurrentSession().get(Account.class, id); }
    public void update(Account a){ sessionFactory.getCurrentSession().update(a); }
}
