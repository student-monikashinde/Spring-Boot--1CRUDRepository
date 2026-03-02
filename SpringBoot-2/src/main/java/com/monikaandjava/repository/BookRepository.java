package com.monikaandjava.repository;

import org.springframework.data.repository.CrudRepository;

import com.monikaandjava.entity.Book;

public interface BookRepository extends CrudRepository<Book, Integer>{

}
