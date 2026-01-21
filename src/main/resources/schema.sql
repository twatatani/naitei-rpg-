DROP TABLE IF EXISTS item CASCADE;
DROP TABLE IF EXISTS arm CASCADE;
DROP TABLE IF EXISTS thing CASCADE;
DROP TABLE IF EXISTS game_status CASCADE;


-- ===============================
-- すべての「物」の基底テーブル
-- ===============================
CREATE TABLE IF NOT EXISTS thing (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    price INTEGER NOT NULL,                     -- お金（他メンバーの定義に合わせて）
    rarity VARCHAR(20)               -- COMMON / RARE / EPIC
);

-- ===============================
-- 消耗品アイテム（Item）
-- ===============================
CREATE TABLE IF NOT EXISTS item (
    id SERIAL PRIMARY KEY,
    thing_id INTEGER NOT NULL REFERENCES thing(id) ON DELETE CASCADE,
    effect VARCHAR(20),              -- "HEAL_HP", "HEAL_MP", "MATERIAL"
    value INTEGER                     -- 回復量や効果量
);

-- ===============================
-- 武具の共通情報（Arm）
-- ===============================
CREATE TABLE IF NOT EXISTS arm (
    id SERIAL PRIMARY KEY,
    thing_id INTEGER NOT NULL REFERENCES thing(id) ON DELETE CASCADE,
    arm_type VARCHAR(20) NOT NULL,   -- "WEAPON", "SHIELD", "ARMOR"
    atk INTEGER DEFAULT 0,
    def INTEGER DEFAULT 0,
    wis INTEGER DEFAULT 0,
    spd INTEGER DEFAULT 0,
    luk INTEGER DEFAULT 0,
    hp INTEGER DEFAULT 0,
    mp INTEGER DEFAULT 0
);

CREATE TABLE IF NOT EXISTS game_status (
    id SERIAL PRIMARY KEY,
    state VARCHAR(32) NOT NULL,
    players_online INT NOT NULL,
    updated_at TIMESTAMP NOT NULL
);


