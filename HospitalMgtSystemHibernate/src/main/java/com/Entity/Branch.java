package com.Entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

import lombok.Data;

@Entity
@Data
public class Branch {
	@Id
	Integer bid;
	String name;
	@OneToOne
	Address addr;
}
