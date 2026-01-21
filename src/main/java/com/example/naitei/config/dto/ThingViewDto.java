package com.example.naitei.config.dto;

import java.util.Map;

import com.example.naitei.entity.ArmType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ThingViewDto {
	/** インスタンスタイプ定義 */
	public enum Type{
		ARM("arm"),ITEM("item");
		private final String code; 
		Type(String code) { this.code = code; } 
		public String getCode() { return code; }
	}
	/** アイテムID */
    private Integer id;
    /** アイテム名 */
    private String name;
    /** 説明 */
    private String description;
    /** 値段 */
    private Integer price;
    /** レア度 */
    private String rarity;
    /** インスタンス種類 */
    private Type type;//arm item
    /** armType */
    private ArmType armType;
    /** 他のフィールド */
    private Map<String,Object> params;
}
