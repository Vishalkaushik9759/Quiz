package com.q.Quiz.hibernate;

import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

public class DBDynamicConnection4Servicefile {
    private static org.hibernate.SessionFactory sessionFactory;
    private static StandardServiceRegistry standardRegistry;
    private static Configuration cfg = new Configuration();
    private static final ThreadLocal<SessionFactory> threadLocal = new ThreadLocal<SessionFactory>();
    public static SessionFactory getSessionFactory(String dbbname,String localhost,String username,String paassword,String port) throws HibernateException {
        try{
            cfg.setProperty("hibernate.connection.url","jdbc:mysql://"+localhost+":"+port+"/"+dbbname)
                    .setProperty("hibernate.connection.username",username)
                    .setProperty("hibernate.connection.password",paassword)
                    .setProperty("hibernate.dialect","org.hibernate.dialect.MySQLInnoDBDialect")
                    .setProperty("hibernate.current_session_context_class","thread")
                    .setProperty("hibernate.connection.release_mode","auto")
                    .setProperty("hibernate.transaction.auto_close_session","false")

                    .setProperty("hibernate.generate_statistics","false")
                    .setProperty("hibernate.hbm2ddl.auto","update")
                    .setProperty("hibernate.format_sql", "false")
                    .setProperty("hibernate.show_sql", "true");
            standardRegistry =
                    new StandardServiceRegistryBuilder().applySettings(cfg.getProperties()).build();
            Metadata metaData =
                    new MetadataSources(standardRegistry).getMetadataBuilder().build();
            sessionFactory = metaData.getSessionFactoryBuilder().build();
        }
        catch (Exception e) {
            // TODO: handle exception
        }
        return sessionFactory;
    }
}
