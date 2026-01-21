package com.example.naitei.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.entity.Item;
import com.example.naitei.repository.ItemMapper;
import com.example.naitei.repository.PlayerItemMapper;
import com.example.naitei.repository.PlayerMapper;
import com.example.naitei.repository.ThingMapper;

@Service
@Transactional
public class ItemService {

    private final ThingMapper thingMapper;
    private final ItemMapper itemMapper;
    private final PlayerItemMapper playerItemMapper; // 追加
    private final PlayerMapper playerMapper; // 追加

    public ItemService(ThingMapper thingMapper,
                       ItemMapper itemMapper,
                       PlayerItemMapper playerItemMapper,
                       PlayerMapper playerMapper) {
        this.thingMapper = thingMapper;
        this.itemMapper = itemMapper;
        this.playerItemMapper = playerItemMapper;
        this.playerMapper = playerMapper;
        
    }

    public void create(Item item) {
        // ① Thing 登録
        thingMapper.insert(item);

        // ② Item 登録
        itemMapper.insert(item);
    }

    public List<Item> findAll() {
        return itemMapper.findAll();
    }

    public Item findById(Integer id) {
        return itemMapper.findById(id);
    }

    public void delete(Integer id) {
        itemMapper.deleteById(id);
    }
//    
//    /** 所持アイテム一覧（DTO） */
//    public List<InventoryDTO> getInventory(Integer playerId) {
//        return playerItemMapper.findInventory(playerId);
//    }
//
//
//    /** アイテムを使用する（プレイヤーに効果を適用） */
//    public void useItem(Integer playerId, Integer itemId) {
//        Integer qty = playerItemMapper.findQuantity(playerId, itemId);
//        if (qty == null || qty <= 0) {
//            throw new IllegalArgumentException("no item");
//        }
//
//        Item item = itemMapper.findById(itemId);
//        if (item == null) throw new IllegalArgumentException("item not found");
//
//        // 1) 在庫を1つ減らす
//        int newQty = qty - 1;
//        if (newQty <= 0) {
//            playerItemMapper.deletePlayerItem(playerId, itemId);
//        } else {
//            playerItemMapper.updateQuantity(playerId, itemId, newQty);
//        }
//
//        // 2) 効果を適用する（簡易例）
//        String eff = item.getEffect();
//        int val = item.getValue() == null ? 0 : item.getValue();
//        // プレイヤーを取得
//        Player p = playerMapper.selectPlayer(playerId);
//        if (p == null) throw new IllegalArgumentException("player not found");
//
//        if ("HEAL_HP".equalsIgnoreCase(eff)) {
//            int newHp = (p.getHp() == null ? 0 : p.getHp()) + val;
//            playerMapper.updateHpMp(playerId, newHp, p.getMp());
//        } else if ("HEAL_MP".equalsIgnoreCase(eff)) {
//            int newMp = (p.getMp() == null ? 0 : p.getMp()) + val;
//            playerMapper.updateHpMp(playerId, p.getHp(), newMp);
//        } else if ("MATERIAL".equalsIgnoreCase(eff)) {
//            // 素材は即効果なし（クラフト素材などで別処理）
//        } else {
//            // 将来の効果拡張ポイント
//        }
//    }
//
//    // DTO
//    @Data
//    public static class InventoryDTO {
//        private Integer itemId;
//        private String name;
//        private String effect;
//        private Integer value;
//        private Integer quantity;
//    }
//    
    public Item findByThingId(Integer thingId) {
        return itemMapper.findByThingId(thingId);
    }
}

