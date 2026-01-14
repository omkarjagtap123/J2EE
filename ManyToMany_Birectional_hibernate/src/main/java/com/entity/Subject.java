package com.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity

public class Subject {

	
	public Integer getSubid() {
		return subid;
	}
	public void setSubid(Integer subid) {
		this.subid = subid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public Long getNo_of_days() {
		return no_of_days;
	}
	public void setNo_of_days(Long no_of_days) {
		this.no_of_days = no_of_days;
	}
	public List<Student> getStudent() {
		return student;
	}
	public void setStudent(List<Student> student) {
		this.student = student;
	}
	@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer subid;
	String sname;
	Long no_of_days;
	@ManyToMany(mappedBy = "subject")
	List<Student> student;
}
/*
 * Basic fundamental datastructure 
 1.Merge Sort
 2.Quick sort
 3.Binary search tree
 4.Singly linked list
 5.doubly linked list
 6.stack
 7.queue
 8.Binary tree
 * */

