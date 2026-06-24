package com.example.student_innovation.controller;

import com.example.student_innovation.pojo.Item;
import com.example.student_innovation.result.Result;
import com.example.student_innovation.service.ItemService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/item")
public class ItemController {
    @Resource
    private ItemService itemService;
    @GetMapping("/getAll")
    public Result<List<Item>>getAll(){
        List<Item>itemList=itemService.getAll();
        return Result.success("操作成功",itemList);
    }

    @GetMapping("/getById")
    public Result<Item>getById(Integer itemId){
        Item item=itemService.getById(itemId);
        return Result.success("操作成功",item);
    }
}
