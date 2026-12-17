package com.practice.jdbc.task_1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Employee extends Person{

	private int employeeId;
	private String designation;
	private double salary;
	private int experience;
	private String companyName;

	public Employee(String name, int age, String gender, int employeeId, String designation, double salary,
			int experience, String companyName) {
		super(name, age, gender);
		this.employeeId = employeeId;
		this.designation = designation;
		this.salary = salary;
		this.experience = experience;
		this.companyName = companyName;
	}
}
