package com.example.naitei.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.entity.Arm;
import com.example.naitei.entity.ArmType;
import com.example.naitei.repository.PlayerArmMapper;
import com.example.naitei.repository.PlayerMapper;

import lombok.Data;

@Service
@Transactional
public class EquipService {

    private final ArmService armService;

	private final PlayerArmMapper playerArmMapper;
	private final PlayerMapper playerMapper;

	public EquipService(
			PlayerArmMapper playerArmMapper,
			PlayerMapper playerMapper, ArmService armService) {
		this.playerArmMapper = playerArmMapper;
		this.playerMapper = playerMapper;
		this.armService = armService;
	}

	/** 装備する */
	public void equip(Integer playerId, ArmType armType, Integer armId) {
		playerArmMapper.equip(playerId, armType.name(), armId);
	}

	/** 外す */
	public void unequip(Integer playerId, ArmType armType) {
		playerArmMapper.unequip(playerId, armType.name());
	}

	@Data
	public class ArmViewDTO {
		private Integer id;
		private String name;
		private int atk;
		private int def;
		private boolean equipped;
	}

	public List<ArmViewDTO> getArmList(
			Integer playerId,
			ArmType armType) {

		List<Arm> arms = playerMapper.findArmsByType(armType.name());
		if (arms == null || arms.isEmpty()) {
			return List.of();
		}

		Integer equippedArmId = playerMapper.findEquippedArmId(playerId, armType.name());

		return arms.stream().map(arm -> {
			ArmViewDTO dto = new ArmViewDTO();
			dto.setId(arm.getId());
			dto.setName(arm.getName());
			dto.setAtk(arm.getAtk());
			dto.setDef(arm.getDef());
			dto.setEquipped(
					equippedArmId != null && equippedArmId.equals(arm.getId()));
			return dto;
		}).toList();
	}

	public Arm getEquippedArmByType(Integer playerId, ArmType armType) {
		Integer armId =playerMapper.findEquippedArmId(playerId, armType.name());
		return armService.findById(armId);
	}
}
