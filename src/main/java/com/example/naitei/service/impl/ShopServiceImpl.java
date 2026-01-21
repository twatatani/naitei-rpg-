package com.example.naitei.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.config.dto.ShopResponseDto;
import com.example.naitei.config.dto.StatusPreviewDto;
import com.example.naitei.config.dto.ThingViewDto;
import com.example.naitei.entity.Arm;
import com.example.naitei.entity.ArmType;
import com.example.naitei.entity.Item;
import com.example.naitei.entity.ItemBox;
import com.example.naitei.entity.Player;
import com.example.naitei.entity.PlayerItem;
import com.example.naitei.exception.NotEnoughMoneyException;
import com.example.naitei.exception.ShopOperationException;
import com.example.naitei.repository.ThingViewMapper;
import com.example.naitei.service.ArmService;
import com.example.naitei.service.EquipService;
import com.example.naitei.service.ItemBoxService;
import com.example.naitei.service.ItemService;
import com.example.naitei.service.MoneyService;
import com.example.naitei.service.PlayerItemService;
import com.example.naitei.service.PlayerService;
import com.example.naitei.service.ShopService;

import lombok.RequiredArgsConstructor;

/**
 * shop 実装クラス
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ShopServiceImpl implements ShopService {

	private final MoneyService moneyService;
	private final ItemBoxService itemBoxService;
	private final PlayerItemService playerItemService;
	private final EquipService equipService;
	private final ArmService armService;
	private final PlayerService playerService;
	private final ItemService itemService;
	private final ThingViewMapper thingViewMapper;

	/** ものを買う 
	 * @throws Exception 
	 */
	@Override
	public void buy(Integer playerId, Integer thingId) throws Exception {
		ThingViewDto tvd = thingViewMapper.thingView(thingId);
		if (tvd == null) {
			throw new IllegalArgumentException("存在しない ThingId です");
		}
		if (!moneyService.canWithdraw(playerId, tvd.getPrice())) {
			throw new NotEnoughMoneyException();
		}
		Item item = null;
		Arm arm = null;
		if (tvd.getType() == ThingViewDto.Type.ITEM) {
			item = itemService.findByThingId(thingId);
		} else if (tvd.getType() == ThingViewDto.Type.ARM) {
			arm = armService.findByThingId(thingId);
		}
		switch (tvd.getType()) {
		case ITEM -> {
			if (itemBoxService.isItemBoxFull(playerId)) {
				throw new ShopOperationException("アイテムボックスが一杯です");
			}
			moneyService.withdraw(playerId, tvd.getPrice());
			itemBoxService.putIntoItemBox(playerId, item.getItemId());
			return;
		}
		case ARM -> {
			sellArm(playerId, tvd.getArmType());
			moneyService.withdraw(playerId, tvd.getPrice());
			equipService.equip(playerId, tvd.getArmType(), arm.getArmId());
			return;
		}
		default -> throw new IllegalArgumentException("購入できない種類の Thing です");
		}
	}

	/** thingを売る
	* @throws Exception 
	*/
	@Override
	public void sell(Integer playerId, Integer slotIndex) throws Exception {
		if (0 <= slotIndex && slotIndex <= 4) {
			sellItem(playerId, slotIndex + 1);
		} else if (5 <= slotIndex && slotIndex <= 7) {
			ArmType armType = switch (slotIndex) {
			case 5 -> ArmType.WEAPON;
			case 6 -> ArmType.ARMOR;
			case 7 -> ArmType.SHIELD;
			default -> throw new IllegalArgumentException("不正なスロット番号です");
			};
			sellArm(playerId, armType);
		} else {
			throw new IllegalArgumentException("不正なスロット番号です。");
		}
	}

	/** 買い情報DTO */
	public ShopResponseDto getBuyResponse(Integer playerId) {
		List<ThingViewDto> buyList = new ArrayList<>();
		for (Item item : itemService.findAll()) {
			buyList.add(thingViewMapper.itemView(item));
		}
		for (Arm arm : armService.findAll()) {
			buyList.add(thingViewMapper.armView(arm));
		}
		return new ShopResponseDto(buyList,
				playerService.getPlayerStatus(playerId),
				moneyService.balanceInquiry(playerId),
				itemBoxService.findAllByPlayerId(playerId),
				null, null, null, ShopResponseDto.ShopMode.BUY);
	}

	/** 買い情報DTO(一商品データ入) */
	public ShopResponseDto getBuyResponse(Integer playerId, Integer thingId) {
		ShopResponseDto srd = getBuyResponse(playerId);
		ThingViewDto tvd = thingViewMapper.thingView(thingId);
		if (tvd == null) {
			srd.setBuyThingView(null);
			srd.setStatusPreview(null);
			return srd;
		}
		srd.setBuyThingView(tvd);
		if (tvd.getType() == ThingViewDto.Type.ITEM) {
			srd.setStatusPreview(null);
		} else if (tvd.getType() == ThingViewDto.Type.ARM) {
			srd.setStatusPreview(calculateEquipPreview(playerId, armService.findByThingId(tvd.getId())));
		}
		return srd;
	}

	/** 売り情報DTO */
	public ShopResponseDto getSellResponse(Integer playerId) {
		ItemBox itemBox = itemBoxService.findAllByPlayerId(playerId);
		List<ThingViewDto> sellList = Arrays.asList(new ThingViewDto[8]);
		for (PlayerItem pi : itemBox.getItems()) {
			if (pi.getItem() == null) { 
				continue;}
			sellList.set(pi.getSlotNo() - 1, thingViewMapper.itemView(pi.getItem()));
		}
		Arm weapon = equipService.getEquippedArmByType(playerId, ArmType.WEAPON);
		Arm armor = equipService.getEquippedArmByType(playerId, ArmType.ARMOR);
		Arm shield = equipService.getEquippedArmByType(playerId, ArmType.SHIELD);
		sellList.set(5, weapon != null ? thingViewMapper.armView(weapon) : null);
		sellList.set(6, armor != null ? thingViewMapper.armView(armor) : null);
		sellList.set(7, shield != null ? thingViewMapper.armView(shield) : null);
		ShopResponseDto srd = new ShopResponseDto();
		srd.setShopList(sellList);
		srd.setHero(playerService.getPlayerStatus(playerId));
		srd.setMoney(moneyService.balanceInquiry(playerId));
		srd.setItemBox(itemBox);
		srd.setMode(ShopResponseDto.ShopMode.SELL);
		return srd;
	}

	/** 売り情報DTO(一商品データ入) */
	public ShopResponseDto getSellResponse(Integer playerId, Integer slotIndex) {
		ShopResponseDto srd = getSellResponse(playerId);
		srd.setSlotNo(slotIndex);
		ThingViewDto tvd = srd.getShopList().get(slotIndex);
		if (tvd == null) {
			srd.setStatusPreview(null);
			return srd;
		}
		if (tvd.getType() == ThingViewDto.Type.ITEM) {
			srd.setStatusPreview(null);
		} else if (tvd.getType() == ThingViewDto.Type.ARM) {
			Arm emptyArm = new Arm(); 
			emptyArm.setAtk(0); 
			emptyArm.setDef(0); 
			emptyArm.setHp(0); 
			emptyArm.setMp(0); 
			emptyArm.setSpd(0); 
			emptyArm.setWis(0); 
			emptyArm.setLuk(0);
			emptyArm.setArmType(tvd.getArmType());
			srd.setStatusPreview(calculateEquipPreview(playerId,emptyArm));
		}
		return srd;
	}

	/* privateメソッド */

	/** アイテムを売る */
	private void sellItem(Integer playerId, int slotNo) throws Exception {
		PlayerItem playerItem = playerItemService.findItem(playerId, slotNo);
		if (playerItem == null) {
			throw new ShopOperationException("このスロットにはアイテムがありません");
		}
		Item item = playerItem.getItem();
		if (item == null) {
			throw new IllegalStateException("このスロットの内容はアイテムではありません");
		}
		Integer price = item.getPrice();
		if (price == null) {
			throw new IllegalStateException("アイテムの価格が設定されていません");
		}
		moneyService.deposit(playerId, price);
		playerItemService.clearSlot(playerId, slotNo);
	}

	/** 装備を売る */
	private void sellArm(Integer playerId, ArmType armType) throws Exception {
		Arm sellArm = equipService.getEquippedArmByType(playerId,armType);
		if (sellArm == null) {
			return;
		}
		Integer price = sellArm.getPrice();
		if (price == null) {
			throw new IllegalStateException("装備の価格が設定されていません");
		}
		moneyService.deposit(playerId, price);
		equipService.unequip(playerId, armType);
	}

	/** 装備前後のデータ */
	private StatusPreviewDto calculateEquipPreview(Integer playerId, Arm newArm) {
		Player player =playerService.getPlayerStatus(playerId);
		Arm currentArm = equipService.getEquippedArmByType(playerId,newArm.getArmType());

		int curAtk = currentArm != null ? currentArm.getAtk() : 0;
		int curDef = currentArm != null ? currentArm.getDef() : 0;
		int curHp = currentArm != null ? currentArm.getHp() : 0;
		int curMp = currentArm != null ? currentArm.getMp() : 0;
		int curSpd = currentArm != null ? currentArm.getSpd() : 0;
		int curWis = currentArm != null ? currentArm.getWis() : 0;
		int curLuk = currentArm != null ? currentArm.getLuk() : 0;

		int afterAtk = player.getTotalAtk() - curAtk + newArm.getAtk();
		int afterDef = player.getTotalDef() - curDef + newArm.getDef();
		int afterHp = player.getTotalHp() - curHp + newArm.getHp();
		int afterMp = player.getTotalMp() - curMp + newArm.getMp();
		int afterSpd = player.getTotalSpd() - curSpd + newArm.getSpd();
		int afterWis = player.getTotalWis() - curWis + newArm.getWis();
		int afterLuk = player.getTotalLuk() - curLuk + newArm.getLuk();

		return new StatusPreviewDto(
				player.getTotalAtk(),
				player.getTotalDef(),
				player.getTotalHp(),
				player.getTotalMp(),
				player.getTotalSpd(),
				player.getTotalWis(),
				player.getTotalLuk(),
				afterAtk, afterDef, afterHp, afterMp, afterSpd, afterWis, afterLuk);
	}

}
