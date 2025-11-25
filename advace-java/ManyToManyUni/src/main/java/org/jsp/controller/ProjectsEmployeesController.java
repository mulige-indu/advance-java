package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.ProjectsEmployeesDao;
import org.jsp.dto.Employees;
import org.jsp.dto.Projects;

public class ProjectsEmployeesController {
	public static void main(String[] args) {
		ProjectsEmployeesDao dao=new ProjectsEmployeesDao();
		
		Employees employee1=new Employees();
		employee1.setBname("indu");
		Employees employee2=new Employees();
		employee2.setBname("sachine");
		
		List<Employees> employees=new ArrayList<Employees>();
		employees.add(employee1);
		employees.add(employee2);
		
		Projects project1=new Projects();
		project1.setName("game");
		project1.setEmployees(employees);
		Projects project2=new Projects();
		project2.setName("games");
		project2.setEmployees(employees);
		
		dao.saveProjects(project1);
		dao.saveProjects(project2);
	}
}
