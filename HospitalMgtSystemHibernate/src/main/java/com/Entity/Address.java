package com.Entity;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Entity
@Data
public class Address {

	@Id
	String pincode;
	String loc;
}
