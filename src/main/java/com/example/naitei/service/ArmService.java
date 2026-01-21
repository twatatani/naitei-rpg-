package com.example.naitei.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.entity.Arm;
import com.example.naitei.repository.ArmMapper;
import com.example.naitei.repository.ThingMapper;

@Service
@Transactional
public class ArmService {

	private final ThingMapper thingMapper;
	private final ArmMapper armMapper;

	public ArmService(ThingMapper thingMapper, ArmMapper armMapper) {
		this.thingMapper = thingMapper;
		this.armMapper = armMapper;
	}

	public void create(Arm arm) {
		// ① Thing として先に登録
		thingMapper.insert(arm);
		// → arm.id に thing.id が入る

		// ② Arm として登録
		armMapper.insert(arm);
	}

	public List<Arm> findAll() {
		return armMapper.findAll();
	}

	public Arm findById(Integer id) {
		return armMapper.findById(id);
	}

	public void delete(Integer id) {
		armMapper.deleteById(id);
	}

	public Arm findByThingId(Integer thingid) {
		return armMapper.findByThingId(thingid);
	}
}
