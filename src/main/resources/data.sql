-- ===================================
-- Thing（装備）
-- ===================================
INSERT INTO thing (id, name, description, price, rarity) VALUES
(1, '木の剣', 'まだまだ初心者向けの木製剣', 50, 'COMMON'),
(2, '銅の剣', '少しだけ戦える銅製剣', 100, 'UNCOMMON'),
(3, '金の剣', '王者気分の金製剣', 300, 'RARE'),
(4, 'ダイアの剣', '伝説級のダイア剣', 1000, 'EPIC'),

(5, '木の鎧', '薄い木の鎧、紙のようだ', 50, 'COMMON'),
(6, '銅の鎧', '少し硬くなった鎧', 120, 'UNCOMMON'),
(7, '金の鎧', '光り輝く金鎧', 350, 'RARE'),
(8, 'ダイアの鎧', '最強級の鎧、着るだけで勇者', 1200, 'EPIC'),

(9, '木の盾', '守り薄い木の盾', 40, 'COMMON'),
(10, '銅の盾', '少し頼れる盾', 90, 'UNCOMMON'),
(11, '金の盾', '金ピカで目立つ盾', 300, 'RARE'),
(12, 'ダイアの盾', '伝説の防御力を誇る盾', 1000, 'EPIC');

-- ===================================
-- Arm（装備詳細）
-- ===================================
INSERT INTO arm (thing_id, arm_type, atk, def, wis, spd, luk, hp, mp) VALUES
(1, 'WEAPON', 5, 0, 0, 1, 0, 0, 0),
(2, 'WEAPON', 10, 0, 0, 2, 0, 0, 0),
(3, 'WEAPON', 20, 0, 0, 3, 1, 0, 0),
(4, 'WEAPON', 35, 0, 0, 4, 2, 0, 0),

(5, 'ARMOR', 0, 3, 0, 0, 0, 10, 0),
(6, 'ARMOR', 0, 6, 0, 0, 0, 20, 0),
(7, 'ARMOR', 0, 12, 0, 0, 1, 40, 0),
(8, 'ARMOR', 0, 25, 0, 0, 2, 80, 0),

(9, 'SHIELD', 0, 2, 0, 0, 0, 5, 0),
(10, 'SHIELD', 0, 5, 0, 0, 0, 10, 0),
(11, 'SHIELD', 0, 12, 0, 0, 1, 20, 0),
(12, 'SHIELD', 0, 25, 0, 0, 2, 50, 0);


-- ===================================
-- Thing（アイテム）
-- ===================================
INSERT INTO thing (id, name, description, price, rarity) VALUES
(101, '履歴書', '就職活動の基本、HP少し回復', 10, 'COMMON'),
(102, '職務経歴書', 'これを出せばHPが中程度回復', 30, 'UNCOMMON'),
(103, '面接官のお褒めメモ', '最高の褒め言葉でHP大量回復', 100, 'RARE'),

-- 素材アイテム
(104, '筆記用具', '武器や道具を作るための素材', 5, 'COMMON'),
(105, '就活ガイドブック', '装備強化の素材として役立つ', 20, 'UNCOMMON');

-- ===================================
-- Item（アイテム詳細）
-- ===================================
INSERT INTO item (thing_id, effect, value) VALUES
(101, 'HEAL_HP', 20),
(102, 'HEAL_HP', 50),
(103, 'HEAL_HP', 100),

-- 素材アイテムは effect="material"、value=0
(104, 'MATERIAL', 0),
(105, 'MATERIAL', 0);

INSERT INTO game_status (id, state, players_online, updated_at)
VALUES (1, 'running', 12, CURRENT_TIMESTAMP)
ON CONFLICT (id)
DO UPDATE SET
    state = EXCLUDED.state,
    players_online = EXCLUDED.players_online,
    updated_at = CURRENT_TIMESTAMP;


