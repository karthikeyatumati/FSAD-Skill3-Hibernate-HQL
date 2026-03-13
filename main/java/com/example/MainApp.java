
package com.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Product p1 = new Product("Laptop","Gaming Laptop",75000,5);
        Product p2 = new Product("Mouse","Wireless Mouse",800,20);

        session.save(p1);
        session.save(p2);

        tx.commit();

        // READ
        session.beginTransaction();
        Product product = session.get(Product.class,1);
        System.out.println("Product Name: "+product.getName());

        // UPDATE
        product.setPrice(70000);
        session.update(product);
        session.getTransaction().commit();

        // DELETE
        session.beginTransaction();
        Product deleteProduct = session.get(Product.class,2);
        session.delete(deleteProduct);
        session.getTransaction().commit();

        session.close();
        HibernateUtil.getSessionFactory().close();
    }
}
