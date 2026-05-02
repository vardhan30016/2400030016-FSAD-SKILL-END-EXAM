package example.main;
import example.dao.*;
import com.example.entity.*;
public class App {
  public static void main(String[] args)
  {
    StudentDao dao=new StudentDao();
    System.out.println("INSERT");
    Students s1=new Students("hari","hari@gamil.com");
    int newId1=dao.insertStudent(s1);
    System.out.println("New Item Inserted"+newId1);
    Students s2=new Students("krishna","krishna@gamil.com");
    int newId2=dao.insertStudent(s2);
    System.out.println("New Item Inserted"+newId2);
    System.out.println("---SELECT BY ID---");
    Students fetchID1=dao.getStudentById(newId1);
    System.out.println("Fetched:"+fetchID1);
    Students fetchID2=dao.getStudentById(newId2);
    System.out.println("Fetched:"+fetchID2);
    System.out.println("---UPDATE ID---");
    boolean updated=dao.UpdateStudentEmail(newId2,"naidu77@gmail.com");
    System.out.println("Updated Record Is"+updated);
    System.out.println("After Updated Record Is"+dao.getStudentById(newId2));
    System.out.println("---DELETE ID---");
    boolean delete=dao.deleteStudent(newId2);
    System.out.println("Deleted Record Is"+delete);
    System.out.println("After Deleted Record Is"+dao.getStudentById(newId2));
    
  }

}