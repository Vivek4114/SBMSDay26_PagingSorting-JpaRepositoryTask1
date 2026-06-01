package com.nit.main.entity;

import org.jspecify.annotations.NonNull;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name = "Book_Db")
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	Long id;
	@NonNull
	String title;
	@NonNull
	String author;
	@NonNull
	Double price;
	@NonNull
	String category;
	@NonNull
	Double rating;
}
