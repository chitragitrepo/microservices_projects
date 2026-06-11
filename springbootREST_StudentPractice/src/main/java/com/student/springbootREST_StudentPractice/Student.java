package com.student.springbootREST_StudentPractice;

import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private int studId;
	private String studName;
	private String Dept;
	private int year;
	public int getStudId() {
		return studId;
	}
	public void setStudId(int studId) {
		this.studId = studId;
	}
	public String getStudName() {
		return studName;
	}
	public void setStudName(String studName) {
		this.studName = studName;
	}
	public String getDept() {
		return Dept;
	}
	public void setDept(String dept) {
		Dept = dept;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	@Override
	public String toString() {
		return "Student [studId=" + studId + ", studName=" + studName + ", Dept=" + Dept + ", year=" + year + "]";
	}
	public Student(int studId, String studName, String dept, int year) {
		super();
		this.studId = studId;
		this.studName = studName;
		Dept = dept;
		this.year = year;
	}
	public Student() {
		super();
	}
	
	

}
