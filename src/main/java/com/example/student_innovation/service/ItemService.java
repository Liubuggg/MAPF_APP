package com.example.student_innovation.service;

import com.example.student_innovation.pojo.Item;

import java.util.List;

public interface ItemService {
    List<Item> getAll();

    Item getById(Integer itemId);
}
