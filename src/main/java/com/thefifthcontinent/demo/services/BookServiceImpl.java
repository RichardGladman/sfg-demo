package com.thefifthcontinent.demo.services;

import org.springframework.stereotype.Service;

import com.thefifthcontinent.demo.domain.Book;
import com.thefifthcontinent.demo.repositories.BookRepository;

@Service
public class BookServiceImpl implements BookService
{
	private final BookRepository bookRepository;
	
	public BookServiceImpl(BookRepository bookRepository)
	{
		super();
		this.bookRepository = bookRepository;
	}

	@Override
	public Iterable<Book> findAll()
	{
		return bookRepository.findAll();
	}

}
