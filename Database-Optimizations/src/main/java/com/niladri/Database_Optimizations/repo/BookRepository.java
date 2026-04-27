package com.niladri.Database_Optimizations.repo;

import com.niladri.Database_Optimizations.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {
}
