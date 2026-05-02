package example.dao;
import com.example.entity.*;
import example.util.HibernateUtil;

import org.hibernate.*;
public class StudentDao {
  
  
  public int insertStudent(Students student)
  {
    Transaction tx=null;
    try(Session session=HibernateUtil.getSessionFactory().openSession())
    {
      tx=session.beginTransaction();
      Integer id=(Integer)session.save(student);
      tx.commit();
      return id;
    }catch(Exception ex)
    {
      System.out.println(ex.getMessage());
      return -1;
    }
  }
  public boolean UpdateStudentEmail(int id,String newEmail)
  {
    Transaction tx=null;
    try(Session session=HibernateUtil.getSessionFactory().openSession())
    {
      tx=session.beginTransaction();
      Students s=session.get(Students.class,id);
      if(s==null)return false;
      s.setEmail(newEmail);
      tx.commit();
      return true;
    }catch(Exception ex)
    {
      System.out.println(ex.getMessage());
      return false;
    }
  }
  public boolean deleteStudent(int id)
  {
    Transaction tx=null;
    try(Session session=HibernateUtil.getSessionFactory().openSession())
    {
      tx=session.beginTransaction();
      Students s=session.get(Students.class,id);
      if(s==null)return false;
      session.refresh(s);
      tx.commit();
      return true;
    }catch(Exception ex)
    {
      System.out.println(ex.getMessage());
      return false;
    }
  }
  public Students getStudentById(int id) {
    try(Session session=HibernateUtil.getSessionFactory().openSession())
    {
      return session.get(Students.class,id);
      
    }catch(Exception ex)
    {
      System.out.println(ex.getMessage());
      return null;
    }
  }

}