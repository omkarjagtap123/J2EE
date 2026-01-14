package com.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.UpdateTimestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="car_info")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {

	@Id
	Integer id;
	String model;
	String brand;
	Double price;
	LocalDate registerDate;
	@UpdateTimestamp
	LocalDateTime time;
}
