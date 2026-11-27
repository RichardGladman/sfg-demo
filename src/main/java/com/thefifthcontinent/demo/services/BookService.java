package com.thefifthcontinent.demo.services;

import com.thefifthcontinent.demo.domain.Book;

public interface BookService
{
	Iterable<Book> findAll();
}
