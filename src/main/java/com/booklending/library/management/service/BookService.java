package com.booklending.library.management.service;

import com.booklending.library.management.dto.UserDto;
import com.booklending.library.management.entity.Book;
import com.booklending.library.management.repository.BookRepository;
import com.booklending.library.management.repository.UserRepository;
import com.booklending.library.management.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

}
