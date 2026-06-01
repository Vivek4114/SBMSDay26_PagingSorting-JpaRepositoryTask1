package com.nit.main.runner;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.nit.main.controller.BookController;
import com.nit.main.entity.Book;

@Component
public class Runner implements CommandLineRunner {

	@Autowired
	BookController control;
 
	@Override
	public void run(String... args) throws Exception {

		Scanner sc = new Scanner(System.in);
		int choice = 0;

		do {
			System.out.println("Enter 1 For the Add the Book ");
			System.out.println("Enter 2 For the Add Multiple Book ");
			System.out.println("Enter 3 For the Find Book By Id : ");
			System.out.println("Enter 4 For the View All Book ");
			System.out.println("Enter 5 For the Update Book Price : ");
			System.out.println("Enter 6 For the  Count The book ");
			System.out.println("Enter 7 For the  Delete book By Id : ");
			System.out.println("Enter 8 For the Delete All Book ");
			System.out.println("Enter 9 For the Exists Book or not  ");
			System.out.println("Enter 10 For the  Paging Sort Default ");
			System.out.println("Enter 11 For the Sort by Price ");
			System.out.println("Enter 12 For the  get Book By Rating :");
			System.out.println("Enter 13 For the  Exist ");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1: {
				System.out.println("Enter the Book title");
				String title = sc.nextLine();
				System.out.println("Enter the Book Author");
				String author = sc.nextLine();
				System.out.println("Enter the Book Price");
				Double price = Double.parseDouble(sc.nextLine());
				System.out.println("Enter the Book Category");
				String category = sc.nextLine();
				System.out.println("Enter the Book Rating");
				Double rating = Double.parseDouble(sc.nextLine());

				Book book = new Book(title, author, price, category, rating);
				control.AddSingleBook(book);

			}
				break;
			case 2: {

				System.out.println("how many record you wnat to insert : ");
				int input = Integer.parseInt(sc.nextLine());
				List<Book> li = new ArrayList<Book>();

				for (int i = 0; i < input; i++) {

					System.out.println("Enter the Book title");
					String title = sc.nextLine();
					System.out.println("Enter the Book Author");
					String author = sc.nextLine();
					System.out.println("Enter the Book Price");
					Double price = Double.parseDouble(sc.nextLine());
					System.out.println("Enter the Book Category");
					String category = sc.nextLine();
					System.out.println("Enter the Book Rating");
					Double rating = Double.parseDouble(sc.nextLine());

					Book book = new Book(title, author, price, category, rating);
					li.add(book);
				}

				control.addMultipleBooks(li);

			}
				break;
			case 3: {
				System.out.println("Enter the Book Id : ");
				Long id = Long.parseLong(sc.nextLine());

				Optional<Book> bookById = control.findByIdBook(id);

				if (bookById.isPresent()) {
					System.out.println("Book is Availble : " + bookById.get());
				} else {
					System.out.println("Book is not Found");
				}

			}
				break;
			case 4: {
				System.out.println("==========See All Book===============\n");
				List<Book> viewAllBook = control.getAllBook();
				viewAllBook.forEach(System.out::println);

			}
				break;
			case 5: {
				System.out.println("Enter the Id : ");
				Long id = Long.parseLong(sc.nextLine());
				System.out.println("Enter teh Price : ");
				Double price = Double.parseDouble(sc.nextLine());

				control.updateBookUseingPrice(id, price);

			}
				break;
			case 6: {
				System.out.println("Total Book Count is : " + control.countBook());

			}
				break;
			case 7: {
				System.out.println("Enter the Id : ");
				Long id = Long.parseLong(sc.nextLine());

				control.deleteBookUsingId(id);

			}
				break;
			case 8: {
				System.out.println("=========== All Book =============");
				control.deleteAllBook();

			}
				break;
			case 9: {
				System.out.println("Enter the Id  for Check Exist : ");
				Long id = Long.parseLong(sc.nextLine());

				control.CheckBookExistOrNotId(id);

			}
				break;
			case 10: {
				System.out.println("Sort useing Pagination Sort Id : ");
				control.paginationSortBook();

			}
				break;
			case 11: {
				System.out.println("Enter the choice [1/0");
				int ch = Integer.parseInt(sc.nextLine());
				control.sortByPrices(ch);

			}
				break;
			case 12: {
				System.out.println("Sorting by useing ");
				System.out.println("Enter the PageNO");
				int pageNo = Integer.parseInt(sc.nextLine());
				System.out.println("Enter teh page Size :  ");
				int pageSize = Integer.parseInt(sc.nextLine());
				System.out.println("Enter the True for Asc Sorting False for Descending sorting :");
				boolean flag = sc.nextBoolean();
				System.out.println("Enter the Colum : ");
				String column = sc.nextLine();
				control.getBookByRatings(pageNo, pageSize, flag, column);

			}
				break;
			case 13: {
				System.out.println("Thank you for visiting our Applicatinon : ");

			}
				break;
			default:
				System.out.println("Enter the Valid Choice ");

			}
		} while (choice != 13);
		
		sc.close();

	}

}
