package com.nuist.spring.service.impl;

import com.nuist.spring.entity.Book;
import com.nuist.spring.mapper.BookMapper;
import com.nuist.spring.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class BookServiceImpl implements BookService {
    private final BookMapper bookMapper;
    @Override
    public Book insert(Book book) {
        bookMapper.insert(book);
        return book;
    }

    @Override
    public int insertBatch(List<Book> bookList) {
        return bookMapper.insertBatch(bookList);
    }

    @Override
    public int update(Book book) {
        return bookMapper.update(book);
    }

    @Override
    public int updateSelective(Book book) {
        return bookMapper.updateSelective(book);
    }

    @Override
    public int deleteById(Long id) {
        return bookMapper.deleteById(id);
    }

    @Override
    public int deleteBatch(List<Long> idList) {
        return bookMapper.deleteBatch(idList);
    }

    @Override
    public Book selectById(Long id) {
        return bookMapper.selectById(id);
    }

    @Override
    public List<Book> selectAll() {
        return bookMapper.selectAll();
    }

    @Override
    public List<Book> selectByCondition(Book book) {
        return bookMapper.selectByCondition(book);
    }
}
