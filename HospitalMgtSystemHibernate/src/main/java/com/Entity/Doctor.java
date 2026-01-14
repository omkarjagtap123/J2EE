package com.Entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;

import lombok.Data;

@Entity
@Data
public class Doctor {

	@Id
	String docid;
	String name;
	String exp;
	@ManyToMany
	List<Patients> patients;
}
