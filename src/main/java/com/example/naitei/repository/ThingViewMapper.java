package com.example.naitei.repository;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.example.naitei.config.dto.ThingViewDto;
import com.example.naitei.entity.Arm;
import com.example.naitei.entity.Item;
import com.example.naitei.entity.Thing;
import com.example.naitei.service.ArmService;
import com.example.naitei.service.ItemService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ThingViewMapper {
	private final ItemService itemService;
	private final ArmService armService;
	/** itemデータ */
	public ThingViewDto itemView(Item item) {
		Map<String, Object> params = new LinkedHashMap<>(); 
		params.put("effect",item.getEffect()); 
		params.put("value",item.getValue()); 
		return new ThingViewDto(
				item.getId(),
				item.getName(),
				item.getDescription(),
				item.getPrice(),
				item.getRarity(),
				ThingViewDto.Type.ITEM,
				null,
				params
				);
	}
	
	/** armデータ */
	public ThingViewDto armView(Arm arm) {
		Map<String, Object> params = new LinkedHashMap<>(); 
		params.put("atk", arm.getAtk()); 
		params.put("def", arm.getDef()); 
		params.put("hp", arm.getHp()); 
		params.put("mp", arm.getMp()); 
		params.put("spd", arm.getSpd()); 
		params.put("wis", arm.getWis()); 
		params.put("luk", arm.getLuk());
		return new ThingViewDto(
				arm.getId(),
				arm.getName(),
				arm.getDescription(),
				arm.getPrice(),
				arm.getRarity(),
				ThingViewDto.Type.ARM,
				arm.getArmType(),
				params
				);
	}
	
	/** thingデータ */
	public ThingViewDto thingView(Integer thingId) {
		Thing thing = returnInstance(thingId);
		if(thing instanceof Item item) {
			return itemView(item);
		}else if(thing instanceof Arm arm){
			return armView(arm);
		}else { 
			throw new IllegalArgumentException("未対応の Thing の種類です"); }
	}
	
	public ThingViewDto thingView(Thing thing) {
		return thingView(thing.getId());
	}
	
	private Thing returnInstance(Integer thingId) {
		Thing item = itemService.findByThingId(thingId);
		if (item != null){
			return item;}
		Thing arm = armService.findByThingId(thingId);
		if (arm != null){
			return arm;}
		throw new IllegalArgumentException("存在しないthingIdです: " + thingId);
	}

}
