package com.example.student_innovation.service.implement;

import com.example.student_innovation.mapper.ItemMapper;
import com.example.student_innovation.pojo.Item;
import com.example.student_innovation.service.ItemService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceImplement implements ItemService {
    @Resource
    private ItemMapper itemMapper;
    @Override
    public List<Item> getAll() {
        List<Item>itemList=itemMapper.selectAll();
        return itemList;
    }

    @Override
    public Item getById(Integer itemId) {
        Item item=itemMapper.findById(itemId);
        return item;
    }
}
