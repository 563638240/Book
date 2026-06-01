package com.nuist.spring.controller;

import com.nuist.spring.entity.Book;
import com.nuist.spring.service.BookService;
import com.nuist.spring.vo.ResultVo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/book")
public class BookController {
    private final BookService bookService;

    @PostMapping
    public ResultVo<Book> insert(@RequestBody Book book) {
        try{
            Book newBook = bookService.insert(book);
            return ResultVo.success(newBook,"新增成功");
        }catch (Exception e){
            return ResultVo.error(e.getMessage());
        }
    }

    @PostMapping("/batch")
    public ResultVo<String> insertBatch(@RequestBody List< Book> bookList){
        try{
            bookService.insertBatch(bookList);
            return ResultVo.success("批量新增成功");
        }catch (Exception e){
            return ResultVo.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResultVo<String> deleteById(@PathVariable Long id){
        try{
            bookService.deleteById(id);
            return ResultVo.success("删除成功");
        }catch (Exception e){
            return ResultVo.error(e.getMessage());
        }
    }

    @DeleteMapping("/batch")
    public ResultVo<String> deleteBatch(@RequestBody List<Long> idList){
        try{
            bookService.deleteBatch(idList);
            return ResultVo.success("批量删除成功");
        }catch (Exception e){
            return ResultVo.error(e.getMessage());
        }
    }

    @PutMapping
    public ResultVo<String> update(@RequestBody Book book){
        try{
            bookService.update(book);
            return ResultVo.success("修改成功");
        }catch (Exception e){
            return ResultVo.error(e.getMessage());
        }
    }

    @PatchMapping
    public ResultVo<String> updateSelective(@RequestBody Book book){
        try{
            bookService.updateSelective(book);
            return ResultVo.success("修改成功");
        }catch (Exception e){
            return ResultVo.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResultVo<Book> selectById(@PathVariable Long id){
        try{
            Book book = bookService.selectById(id);
            return ResultVo.success(book,"查询成功");
        }catch (Exception e){
            return ResultVo.error(e.getMessage());
        }
    }

    @GetMapping
    public ResultVo<List<Book>> selectAll(){
        try{
            List<Book> bookList = bookService.selectAll();
            return ResultVo.success(bookList,"查询成功");
        }catch (Exception e){
            return ResultVo.error(e.getMessage());
        }
    }

    @PostMapping("/search")
    public ResultVo<List<Book>> selectByCondition(@RequestBody Book book){
        try{
            List<Book> bookList = bookService.selectByCondition(book);
            return ResultVo.success(bookList,"查询成功");
        }catch (Exception e){
            return ResultVo.error(e.getMessage());
        }
    }


}
