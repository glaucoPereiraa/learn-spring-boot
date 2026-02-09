package br.com.starling.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.starling.model.Person;

public interface PersonRepositoryInterface extends JpaRepository<Person, Long> {}
