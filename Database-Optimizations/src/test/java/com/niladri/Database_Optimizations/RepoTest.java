package com.niladri.Database_Optimizations;

import com.niladri.Database_Optimizations.entity.Author;
import com.niladri.Database_Optimizations.repo.AuthorRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.TimeZone;

@SpringBootTest
public class RepoTest {

    @BeforeAll
    static void init() {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
    }

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void test1() {
        System.out.println("JVM TimeZone = " + java.util.TimeZone.getDefault());
    }

    @Test
    void insertAuthor() {
        authorRepository.save(
                Author.builder().id(1).name("Author2").build()
        );
    }

    @Test
    @Transactional
    public void test(){
//        List<Author> allAuthors = authorRepository.findAll();
        List<Author> allAuthors = authorRepository.findBooksWithAuthor();

        for(Author author : allAuthors){
            author.getBooks().stream().forEach(elem -> System.out.println(elem.getName() + " by " + author.getName()));
        }

    }
}
