package com.klu.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.klu.entity.Product;
import com.klu.loader.ProductDataLoader;
import com.klu.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        ProductDataLoader.loadSampleProducts(session);
        sortProductsByPriceAscending(session);

        getFirstThreeProducts(session);        // Pagination
        countTotalProducts(session);           // Aggregate
        findProductsStartingWith(session,"D"); // LIKE

        session.close();
        factory.close();
    }

    //  SORT 
    public static void sortProductsByPriceAscending(Session session) {

        String hql = "FROM Product p ORDER BY p.price ASC";

        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> products = query.list();

        for(Product p : products){
            System.out.println(p);
        }
    }

    //  PAGINATION 
    public static void getFirstThreeProducts(Session session) {

        String hql = "FROM Product p";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> products = query.list();

        for(Product p : products){
            System.out.println(p);
        }
    }

    // AGGREGATE 
    public static void countTotalProducts(Session session) {

        String hql = "SELECT COUNT(p) FROM Product p";

        Query<Long> query = session.createQuery(hql, Long.class);

        Long count = query.uniqueResult();

        System.out.println("Total Products = " + count);
    }

    // LIKE 
    public static void findProductsStartingWith(Session session,String prefix) {

        String hql = "FROM Product p WHERE p.name LIKE :pattern";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setParameter("pattern", prefix + "%");

        List<Product> products = query.list();

        for(Product p : products){
            System.out.println(p.getName());
        }
    }
}