package com.nuist.spring.mapper;

import com.nuist.spring.entity.Book;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BookMapper {
    int insert(Book book);
    int insertBatch(@Param("bookList") List<Book> bookList);
    int update(Book book);
    int updateSelective(Book book);
    int deleteById(Long id);
    int deleteBatch(@Param("idList") List<Long> idList);
    Book selectById(Long id);
    List<Book> selectAll();
    List<Book> selectByCondition(Book book);
}
