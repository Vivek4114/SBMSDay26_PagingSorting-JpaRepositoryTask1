package com.nit.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.nit.main.entity.Book;
import com.nit.main.repository.BookRepository;

@Service
public class BookService implements IBookService {

 
	@Autowired
	BookRepository repo;

 
	@Override
	public Book addBook(Book book) {

//		if (repo.existsById(book.getId())) {
//			System.out.println("Book is Already Existed : ");
//			return null;
//		}

		System.out.println("Book saved Succesfully");
		return repo.save(book);

	}

	@Override
	public List<Book> addMultipleBook(Iterable<Book> books) {
		return repo.saveAll(books);
	}

	@Override
	public Optional<Book> findBookById(Long id) {

		Optional<Book> byId = repo.findById(id);
		return byId;
	}

	@Override
	public List<Book> viewAllBook() {
		List<Book> all = repo.findAll();
		return all;
	}

	@Override
	public void updateBookPrice(Long id, Double price) {

		if (repo.existsById(id)) {

			Optional<Book> byId = repo.findById(id);

			Book book = byId.get();

			book.setPrice(price);
			repo.save(book);
			System.out.println("Book is Updated Succssfully...");

		} else {

			System.out.println("Book is already Availbe with  " + id + " and " + price);
		}

	}

	@Override
	public Long count() {
		return repo.count();
	}

	@Override
	public void deleteBookById(Long id) {

		if (repo.existsById(id)) {

			repo.deleteById(id);
			System.out.println("Book is delted successfully");
		} else {
			System.out.println("Book id is not Exist");
		}

	}

	@Override
	public void deleteAllBook() {

		if (repo.count() > 1) {
			repo.deleteAll();
			System.out.println("All book is Deleted Succussfully");
		} else {
			System.out.println("Table is empty No Book found");
		}

	}

	@Override
	public boolean checkExistById(Long id) {

		return repo.existsById(id);
	}

	@Override
	public void paginationSort() {

		Sort sort = Sort.by(Direction.ASC, "id");

		Pageable pagable = PageRequest.of(2, 4, sort);

		Page<Book> all = repo.findAll(pagable);

		all.getContent().forEach(System.out::println);

	}

	@Override
	public void sortByPrice(int choice) {

		boolean result = choice == 1 ? true : false;

		
		Sort sort = Sort.by(result ? Direction.ASC : Direction.DESC, "price");

		repo.findAll(sort).forEach(System.out::println);
		

	}

	@Override
	public void getBookByRating(int pageNo, int pageSize, Boolean direct, String... rating) {

		Sort sort = Sort.by(direct ? Direction.ASC : Direction.DESC, rating);

		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		repo.findAll(pageable).getContent().forEach(System.out::println);

	}

}
