package com.example.naitei.config.dto;

import java.util.ArrayList;
import java.util.List;

import com.example.naitei.entity.ItemBox;
import com.example.naitei.entity.Money;
import com.example.naitei.entity.Player;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShopResponseDto {
	/** ショップモード定義 */
	public enum ShopMode{
		BUY,SELL
	}
	
	/** 全商品リスト */
	private List<ThingViewDto> shopList=new ArrayList<>();
	/** プレイヤー */
	private Player hero;
	/** 所持金 */
	private Money money;
	/** 所持品 */
	private ItemBox itemBox;
	/** 装備前後のデータ */
	private StatusPreviewDto statusPreview;
	/** 売りスロットNo（SELL のときのみ使用) */
	private Integer slotNo;
	/** 買うものデータ（BUY のときのみ使用)*/
	private ThingViewDto buyThingView;
	/** 売り買いモード */
	private ShopMode mode;
	
}
