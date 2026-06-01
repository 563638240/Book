package com.nuist.spring.service;

import com.nuist.spring.entity.Book;

import java.util.List;

public interface BookService {
    Book insert(Book book);
    int insertBatch(List<Book> bookList);
    int update(Book book);
    int updateSelective(Book book);
    int deleteById(Long id);
    int deleteBatch(List<Long> idList);
    Book selectById(Long id);
    List<Book> selectAll();
    List<Book> selectByCondition(Book book);


}
