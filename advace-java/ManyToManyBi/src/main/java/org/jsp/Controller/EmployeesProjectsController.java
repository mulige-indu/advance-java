package org.jsp.Controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.EmployeesProjectsDao;
import org.jsp.dto.Employees;
import org.jsp.dto.Projects;

public class EmployeesProjectsController {
	public static void main(String[] args) {
		EmployeesProjectsDao dao=new EmployeesProjectsDao();
		
		Employees employee1=new Employees();
		employee1.setName("indu");
		Employees employee2=new Employees();
		employee2.setName("sachin");
		
		List<Employees> employees=new ArrayList<Employees>();
		employees.add(employee1);
		employees.add(employee2);
		
		Projects project1=new Projects();
		project1.setName("moon");
		project1.setEmployees(employees);
		Projects project2=new Projects();
		project2.setName("sun");
		project2.setEmployees(employees);
		
		List<Projects> projects=new ArrayList<Projects>();
		projects.add(project1);
		projects.add(project2);
		
		employee1.setProjects(projects);
		employee2.setProjects(projects);
		
		dao.saveEmployees(employee2);
		dao.saveEmployees(employee1);
	}
}
