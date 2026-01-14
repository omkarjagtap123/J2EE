package com.Entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import lombok.Data;

@Entity
@Data
public class Hospital {
	@Id
	String name;
	String phoneNo;
	String email;
	@OneToMany
	List<Patients> p;
	@OneToMany
	List<Doctor> d;
}
