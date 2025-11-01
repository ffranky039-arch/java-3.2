package com.example.partc;
import org.springframework.context.annotation.*;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import javax.sql.DataSource;
import org.h2.jdbcx.JdbcDataSource;
import java.util.Properties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
@Configuration
@ComponentScan(basePackages = "com.example.partc")
@EnableTransactionManagement
public class AppConfig {
    @Bean
    public DataSource dataSource(){
        JdbcDataSource ds = new JdbcDataSource();
        ds.setURL("jdbc:h2:mem:bankdb;DB_CLOSE_DELAY=-1");
        ds.setUser("sa"); ds.setPassword(""); return ds;
    }
    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource ds){
        LocalSessionFactoryBean lsfb = new LocalSessionFactoryBean();
        lsfb.setDataSource(ds);
        lsfb.setPackagesToScan("com.example.partc");
        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
        props.put("hibernate.hbm2ddl.auto", "update");
        props.put("hibernate.show_sql", "true");
        lsfb.setHibernateProperties(props);
        return lsfb;
    }
    @Bean
    @Autowired
    public HibernateTransactionManager transactionManager(LocalSessionFactoryBean sf){
        HibernateTransactionManager tm = new HibernateTransactionManager();
        tm.setSessionFactory(sf.getObject());
        return tm;
    }
}
