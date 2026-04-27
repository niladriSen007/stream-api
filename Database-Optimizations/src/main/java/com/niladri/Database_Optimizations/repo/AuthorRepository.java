package com.niladri.Database_Optimizations.repo;

import com.niladri.Database_Optimizations.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author,Integer> {

    @Query("select a from Author a join fetch a.books")
    List<Author> findBooksWithAuthor();
}
