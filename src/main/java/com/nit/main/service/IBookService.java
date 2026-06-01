package com.nit.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.nit.main.entity.Book;

public interface IBookService {
	
	public Book addBook(Book book);
	
	public  List<Book> addMultipleBook(Iterable<Book> books);
	
	public Optional<Book> findBookById(Long id);
	
	public  List<Book> viewAllBook();
	
	public void updateBookPrice(Long id,Double price);
	
	public Long count();
	
	public void deleteBookById(Long id);
	
	public void deleteAllBook();
	
	public boolean checkExistById(Long id);
	
	public void paginationSort();
	
	public void sortByPrice(int choice);
	
	public void getBookByRating(int pageNo, int pageSize,  Boolean sort, String  ...rating) ;

}
