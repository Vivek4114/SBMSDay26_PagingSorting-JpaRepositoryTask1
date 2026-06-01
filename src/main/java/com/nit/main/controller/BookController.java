package com.nit.main.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nit.main.entity.Book;
import com.nit.main.service.BookService;

@Controller
public class BookController {

	@Autowired
	BookService service;

	public Book AddSingleBook(Book book) {
		return service.addBook(book);
	}

	public List<Book> addMultipleBooks(Iterable<Book> book) {

		return service.addMultipleBook(book);
	}

	public Optional<Book> findByIdBook(Long id) {
		return service.findBookById(id);
	}

	public List<Book> getAllBook() {
		return service.viewAllBook();
	}

	public void updateBookUseingPrice(Long id, Double price) {
		service.updateBookPrice(id, price);
	}

	public Long countBook() {
		return service.count();
	}

	public void deleteBookUsingId(Long id) {
		service.deleteBookById(id);
	}

	public void deleteAllBook() {
		service.deleteAllBook();
	}

	public boolean CheckBookExistOrNotId(Long Id) {
		return service.checkExistById(Id);
	}

	public void paginationSortBook() {
		service.paginationSort();
	}

	public void sortByPrices(int choice) {
		service.sortByPrice(choice);
	}

	public void getBookByRatings(int pageNo, int pageSize, Boolean direction, String... name) {
		service.getBookByRating(pageNo, pageSize, direction, name);
	}

}
