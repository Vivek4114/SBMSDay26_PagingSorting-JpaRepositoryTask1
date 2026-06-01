package com.nit.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.main.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
	

}
