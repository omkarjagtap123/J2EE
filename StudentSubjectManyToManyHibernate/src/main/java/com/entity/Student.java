package com.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

import lombok.Data;

@Entity
@Data
public class Student {
	
	@Id
	Integer sid;
	String name;
	Integer age;
	
	@ManyToMany
	List<Subject> subject;
}
