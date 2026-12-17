package com.practice.jdbc.task_1;

public class Main {

	public static void main(String[] args) {

		EmployeeJDBCConnection employeeJDBCConnection=new EmployeeJDBCConnection();
		
		Employee employee=new Employee();
		employeeJDBCConnection.selectOperation(employee);
	}

}
