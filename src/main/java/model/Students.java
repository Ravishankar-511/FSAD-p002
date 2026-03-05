/*Entity class*/
// Entity class is a simple Java class that represents a table in a database. And entity class should have getters and setters
/*Represents a database table
Fields → columns
Objects → rows
Uses getters and setters
Managed by JPA / Hibernate*/
package model;

public class Students {
      int rollno;
      String name;
      String dept;
      public Students(int rollno, String name, String dept)
      {
    	  this.rollno=rollno;
    	  this.name=name;
    	  this.dept=dept;
      }
	  public int getRollno() {
		  return rollno;
	  }
	  public void setRollno(int rollno) {
		  this.rollno = rollno;
	  }
	  public String getName() {
		  return name;
	  }
	  public void setName(String name) {
		  this.name = name;
	  }
	  public String getDept() {
		  return dept;
	  }
	  public void setDept(String dept) {
		  this.dept = dept;
	  }
}
