
package com.example;

import org.hibernate.*;
import org.hibernate.query.Query;
import java.util.List;

public class HQLDemo {

 public static void main(String[] args) {

  Session session = HibernateUtil.getSessionFactory().openSession();
  Transaction tx = session.beginTransaction();

  // Insert sample products
  session.save(new Product("Laptop","Electronics",70000,5));
  session.save(new Product("Mouse","Electronics",800,20));
  session.save(new Product("Keyboard","Electronics",1500,15));
  session.save(new Product("Chair","Furniture",4500,8));
  session.save(new Product("Table","Furniture",6500,3));
  session.save(new Product("Pen","Stationery",20,100));
  session.save(new Product("Notebook","Stationery",60,50));

  tx.commit();

  // Sort by price ascending
  Query<Product> q1 = session.createQuery("from Product order by price asc", Product.class);
  List<Product> list1 = q1.list();
  System.out.println("Price ASC:");
  list1.forEach(p->System.out.println(p.getName()+" "+p.getPrice()));

  // Sort by price descending
  Query<Product> q2 = session.createQuery("from Product order by price desc", Product.class);
  System.out.println("Price DESC:");
  q2.list().forEach(p->System.out.println(p.getName()+" "+p.getPrice()));

  // Sort by quantity highest first
  Query<Product> q3 = session.createQuery("from Product order by quantity desc", Product.class);
  System.out.println("Quantity Highest:");
  q3.list().forEach(p->System.out.println(p.getName()+" "+p.getQuantity()));

  // Pagination first 3
  Query<Product> page1 = session.createQuery("from Product", Product.class);
  page1.setFirstResult(0);
  page1.setMaxResults(3);
  System.out.println("First 3 products:");
  page1.list().forEach(p->System.out.println(p.getName()));

  // Pagination next 3
  Query<Product> page2 = session.createQuery("from Product", Product.class);
  page2.setFirstResult(3);
  page2.setMaxResults(3);
  System.out.println("Next 3 products:");
  page2.list().forEach(p->System.out.println(p.getName()));

  // Aggregate functions
  Long count = (Long)session.createQuery("select count(*) from Product").uniqueResult();
  System.out.println("Total products: "+count);

  Long available = (Long)session.createQuery("select count(*) from Product where quantity>0").uniqueResult();
  System.out.println("Available products: "+available);

  Object[] minmax = (Object[])session.createQuery("select min(price), max(price) from Product").uniqueResult();
  System.out.println("Min price: "+minmax[0]);
  System.out.println("Max price: "+minmax[1]);

  // Group by description
  List<Object[]> group = session.createQuery("select description, count(*) from Product group by description").list();
  group.forEach(r->System.out.println(r[0]+" "+r[1]));

  // Price range filter
  Query<Product> range = session.createQuery("from Product where price between 1000 and 70000", Product.class);
  range.list().forEach(p->System.out.println("Range: "+p.getName()));

  // LIKE queries
  session.createQuery("from Product where name like 'L%'",Product.class).list()
  .forEach(p->System.out.println("Starts with L: "+p.getName()));

  session.createQuery("from Product where name like '%e'",Product.class).list()
  .forEach(p->System.out.println("Ends with e: "+p.getName()));

  session.createQuery("from Product where name like '%top%'",Product.class).list()
  .forEach(p->System.out.println("Contains top: "+p.getName()));

  session.close();
  HibernateUtil.getSessionFactory().close();
 }
}
