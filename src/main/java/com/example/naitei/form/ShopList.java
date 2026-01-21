package com.example.naitei.form;

import java.util.ArrayList;
import java.util.List;

import com.example.naitei.entity.Arm;
import com.example.naitei.entity.Item;
import com.example.naitei.entity.Thing;
import com.example.naitei.service.ArmService;
import com.example.naitei.service.ItemService;

import lombok.RequiredArgsConstructor;

/**
 * お店（品物）
 */
@RequiredArgsConstructor
public class ShopList {
	private final ArmService armService;
	private final ItemService itemService;
	private static List<Arm> armStock;
	private static List<Item> itemStock;
	{setArmStock();setItemStock();}
	
	private void setArmStock() {
		armStock=armService.findAll();
	}
	private void setItemStock() {
		itemStock=itemService.findAll();
	}
	
	public static List<Thing> getAllStock(){
		List<Thing> thingStock = new ArrayList<Thing>();
		for(Item i:itemStock) {
			thingStock.add((Thing)i);
		}
		for(Arm a:armStock) {
			thingStock.add((Thing)a);
		}
		return thingStock;
	}
	
	public static List<Arm> getArmStock(){
		return armStock;
	}
	
	public static List<Item> getItemStock(){
		return itemStock;
	}
}
