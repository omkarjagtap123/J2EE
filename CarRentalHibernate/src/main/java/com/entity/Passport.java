package com.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Entity
@Data
public class Passport
{
	@Id
	String passport_no;
	String address;
	String no_of_travel;
	 
}
