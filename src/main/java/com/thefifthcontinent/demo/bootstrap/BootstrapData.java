package com.thefifthcontinent.demo.bootstrap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.thefifthcontinent.demo.domain.Author;
import com.thefifthcontinent.demo.domain.Book;
import com.thefifthcontinent.demo.domain.Publisher;
import com.thefifthcontinent.demo.repositories.AuthorRepository;
import com.thefifthcontinent.demo.repositories.BookRepository;
import com.thefifthcontinent.demo.repositories.PublisherRepository;

@Component
public class BootstrapData implements CommandLineRunner
{
	private final AuthorRepository authorRepository;
	private final BookRepository bookRepository;
	private final PublisherRepository publisherRepository;


	public BootstrapData(AuthorRepository authorRepository, BookRepository bookRepository, PublisherRepository publisherRepository)
	{
		super();
		this.authorRepository = authorRepository;
		this.bookRepository = bookRepository;
		this.publisherRepository = publisherRepository;
	}

	@Override
	public void run(String... args) throws Exception
	{
		Author eric = new Author();
		eric.setFirstName("Eric");
		eric.setLastName("Evans");
		
		Book ddd = new Book();
		ddd.setTitle("Domain Driven Development");
		ddd.setIsbn("1234567");
		
		Publisher publisher = new Publisher("Ariel Publishing", "TN28 8RQ");
		Publisher savedPublisher = publisherRepository.save(publisher);
		ddd.setPublisher(publisher);
		
		Author ericSaved = authorRepository.save(eric);
		Book dddSaved = bookRepository.save(ddd);
		
		ericSaved.getBooks().add(dddSaved);
		authorRepository.save(ericSaved);
		
		dddSaved.getAuthors().add(ericSaved);
		bookRepository.save(dddSaved);
	}

}
