package com.example.naitei.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.entity.Thing;
import com.example.naitei.repository.ThingMapper;

@Service
@Transactional
public class ThingService {

    private final ThingMapper thingMapper;

    public ThingService(ThingMapper thingMapper) {
        this.thingMapper = thingMapper;
    }
    
    /**
     * 全thingデータリスト
     * @return
     */
    public List<Thing> findAll() {
        return thingMapper.findAll();
    }
    /**
     * thing(1件)データ
     * @param id thing id
     * @return thing
     */
    public Thing findById(Integer id) {
        return thingMapper.findById(id);
    }

    public void create(Thing thing) {
        thingMapper.insert(thing);
    }

    public void delete(Integer id) {
    	thingMapper.deleteById(id);
    }
//    public void update(Thing thing) {
//        thingMapper.update(thing);
//    }

}
