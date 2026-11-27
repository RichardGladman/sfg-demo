package com.thefifthcontinent.demo.repositories;

import org.springframework.data.repository.CrudRepository;

import com.thefifthcontinent.demo.domain.Publisher;

public interface PublisherRepository extends CrudRepository<Publisher, Long>
{

}
