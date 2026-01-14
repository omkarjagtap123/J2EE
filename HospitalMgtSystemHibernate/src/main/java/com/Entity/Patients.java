package com.Entity;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import lombok.Data;

@Entity
@Data
public class Patients {

	@Id
	String phoneNo;
	String name;
	String age;
	LocalDate admit_date;
	LocalDate recover_date;
	@ManyToMany(mappedBy = "patients")
	List<Doctor> doctor;
	@OneToOne
	Address addr;
}
