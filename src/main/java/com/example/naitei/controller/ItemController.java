package com.example.naitei.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.naitei.entity.Item;
import com.example.naitei.repository.ItemMapper;
import com.example.naitei.repository.ThingMapper;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class ItemController {

    private final ItemMapper itemMapper;
    private final ThingMapper thingMapper;
    
    @GetMapping("/item")
    public String showItemPage(Model model) {
        model.addAttribute("things", thingMapper.findAll());
//        for(var t: thingMapper.findAll()) {
//        	System.out.println(t.getImg());
//        }
        return "item";
    }


    @GetMapping("/api/item/{id}")
    @ResponseBody
    public Item getItemData(@PathVariable Integer id) {
        return itemMapper.findById(id);
    }
}