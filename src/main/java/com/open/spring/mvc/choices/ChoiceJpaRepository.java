package com.open.spring.mvc.choices;

import org.springframework.data.jpa.repository.JpaRepository;

/** Choice is the entity and Long is the type of its id. findAll, findById, count and save come from JpaRepository. */
public interface ChoiceJpaRepository extends JpaRepository<Choice, Long> {
}
