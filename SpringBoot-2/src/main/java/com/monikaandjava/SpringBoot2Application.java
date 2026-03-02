package com.monikaandjava;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.monikaandjava.repository.BookRepository;

@SpringBootApplication
public class SpringBoot2Application implements CommandLineRunner{

	
	public static void main(String[] args) {
	ConfigurableApplicationContext context = SpringApplication.run(SpringBoot2Application.class, args);
	}

	@Autowired
	BookRepository repositary;
	
	@Override
	public void run(String... args) throws Exception {
	System.out.println("run method called..");
		
//	Book book = new Book();
//	book.setId(4);
//	book.setName("Mrutunjay");
//	book.setPrice(700.0);
//	book.setQty(15);
//	
//	Book book2 = new Book();
//	book2.setId(6);
//	book2.setName("Abhilashya");
//	book2.setPrice(100.0);
//	book2.setQty(50);
//	//repositary.save(book);
//	repositary.saveAll(List.of(book,book2));
	
	
//	Optional<Book> op = repositary.findById(1);
//	if(op.isPresent()) {
//		Book book = op.get();
//		System.out.println(book);
//	}
//	else {
//		System.out.println("id is not present");
//	}
	
	
//     Iterable<Book> itr = repositary.findAllById(List.of(2,5));
//     for(Book b : itr) {
//    	 System.out.println(b);
//     }
	
	//repositary.findAllById(List.of(2,4,5)).forEach(i->System.out.println(i));
     
	//repositary.findAll().forEach(i->System.out.println(i));
	
//	Boolean b = repositary.existsById(1);
//	System.out.println(b);
	
//	long l = repositary.count();
//	System.out.println(l);
//	
	
	repositary.deleteById(1);
	
	}

}
