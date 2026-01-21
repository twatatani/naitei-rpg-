/* =====================
   グローバル変数
===================== */
let selectedMagic = null;
let playerTurn = true; // true のときプレイヤー操作可能
let isLassBoss = false;

// monsterCount は Thymeleaf から自動取得する場合
// const monsterCount = 2; // ← 手動は不要

// ---------------------------
// HTML からラスボス判定を自動取得
// ---------------------------
document.addEventListener("DOMContentLoaded", () => {
    const enemies = document.querySelectorAll(".enemy-container");
    isLassBoss = Array.from(enemies).some(enemy => enemy.dataset.isBoss === "true");
    
    console.log("ラスボスいる？", isLassBoss);

    // monsterCount も自動取得可能
    window.monsterCount = enemies.length;
});

// 敵名（.enemy）にマウスを乗せたら矢印表示
document.querySelectorAll('.enemy').forEach(enemy => {
    enemy.addEventListener('mouseenter', (event) => {
        const idx = event.currentTarget.dataset.monster;
        const enemyContainer = document.querySelector(`.enemy-container[data-monster="${idx}"]`);
        if (enemyContainer) {
            const arrow = enemyContainer.querySelector('.arrow');
            if (arrow) arrow.style.display = 'block';
        }
    });

    enemy.addEventListener('mouseleave', (event) => {
        const idx = event.currentTarget.dataset.monster;
        const enemyContainer = document.querySelector(`.enemy-container[data-monster="${idx}"]`);
        if (enemyContainer) {
            const arrow = enemyContainer.querySelector('.arrow');
            if (arrow) arrow.style.display = 'none';
        }
    });
});

document.addEventListener("DOMContentLoaded", () => {
    const enemies = document.querySelectorAll(".enemy-container");

    setTimeout(() => {  // 1秒後に実行
        enemies.forEach(enemy => {
            const img = enemy.querySelector("img.monster");
            if (!img) return;

            const isBoss = enemy.dataset.isBoss?.toLowerCase() === "true";
            if (isBoss) {
                img.style.width = "450px";
                img.style.height = "450px";
                img.style.transition = "all 0.3s ease";
                img.style.position = "absolute";  // レイアウトに影響させない
                img.style.top = "-290px";         // 上に移動
                img.style.left = "50%";           // 横中央
                img.style.transform = "translateX(-50%)"; // 中央揃え
                img.style.zIndex = "10";          // 他の要素より前に表示
            } else {
                img.style.width = "150px";
                img.style.height = "150px";
                img.style.position = "relative"; // 通常の敵は元の位置
            }
        });
    }, 1000); // 1000ms = 1秒
});


/* =====================
   初期化
===================== */
backToMain();

/* =====================
   コマンド表示
===================== */
function showBattleMenu() {
    if (!playerTurn) return;
    const commandWindow = document.getElementById("commandWindow");
    commandWindow.innerHTML = `
        <div class="battleInfoCommand" onclick="attack(); showCancelMenu()">こうげき</div>
        <div class="battleInfoCommand" onclick="defence()">ぼうぎょ</div>
        <div class="battleInfoCommand" onclick="magic()">まほう</div>
        <div class="battleInfoCommand" onclick="item()">どうぐ</div>
        <div class="battleInfoCommand" onclick="backToMain()">もどる</div>
    `;
}

function showCancelMenu() {    
    const commandWindow = document.getElementById("commandWindow");
    
    commandWindow.innerHTML = `
        <div class="battleInfoCommand" 
             onclick="
                 if(!playerTurn) return;  // 敵ターンなら何もしない
                 resetSelectableEnemies(); 
                 document.getElementById('messageWindow')._fixed = false;
                 showMessage('', 0);
                 backToMain();
             ">
            キャンセル
        </div>
    `;
}


function backToMain() {
    if (!playerTurn) return;
	
    const commandWindow = document.getElementById("commandWindow");
    commandWindow.innerHTML = `
        <div class="battleInfoCommand" onclick="showBattleMenu()">たたかう</div>
        <div class="battleInfoCommand" onclick="runMenu()">にげる</div>
    `;
	const itemWindow = document.getElementById("itemWindow");
	    const mainCommands = document.querySelectorAll(".battleInfoCommand");

	    // アイテムウィンドウを隠す
	    itemWindow.style.display = "none";

	    // メインコマンドを表示
	    mainCommands.forEach(btn => btn.style.display = "block");

	    console.log("メイン画面に戻りました");
	
	
    resetSelectableEnemies();
}

function runMenu(){
    if(!playerTurn) return;
    const commandWindow = document.getElementById("commandWindow");
    commandWindow.innerHTML=`
        <div class="battleInfoCommand" onclick="run()">にげる</div>
        <div class="battleInfoCommand" onclick="backToMain()">キャンセル</div>
    `;
}

/* =====================
   逃走
===================== */
function run() {
    if (!playerTurn) return;

    // ボスの場合は逃げられない
    if (isLassBoss === true) {
        showMessage("ボス戦では逃げられない！", 2000);
        return; // ここで終了
    }

    const playerName = document.getElementById("playerName").textContent;
    showMessage(`${playerName}は逃げ出した！`, 1500);

    setTimeout(() => {
        window.location.href = "http://localhost:8080/dungeon/run";
    }, 1500);
}


/* =====================
   攻撃
===================== */
function attack() {
    if (!playerTurn) return;
    selectedMagic = null;
    enableEnemySelection();
    showFixedMessage("攻撃する敵を選んでください");
}

/* =====================
   魔法
===================== */
function magic() {
    if (!playerTurn) return;
    resetSelectableEnemies();
    document.getElementById("magicWindow").style.display = "flex";
    showFixedMessage("使用する魔法を選んでください");
}

function useMagic(dataset) {
    if (!playerTurn) return;

    const magicName = dataset.name;
    const mpCost = parseInt(dataset.mpCost) || 0;
    const magicType = dataset.type;

    const playerHpCell = document.getElementById("playerHp");
    const playerMpCell = document.getElementById("playerMp");

    let currentHp = parseInt(playerHpCell.textContent) || 0;
    let currentMp = parseInt(playerMpCell.textContent) || 0;

    const playerMaxHp = parseInt(document.getElementById("playerTotalHp").value) || 0;

    const box = document.getElementById("messageWindow");

    // MP不足
    if (currentMp < mpCost) {
        box._fixed = false;
        showMessage("MPが足りない！", 1500);
        return;
    }

    // MP消費
    currentMp -= mpCost;
    playerMpCell.textContent = currentMp;

    // fixed解除（重要）
    box._fixed = false;

    /* =====================
       回復魔法
    ===================== */
    if (magicType === "heal") {
        playerTurn = false;

        const healAmount = Math.min(30, playerMaxHp - currentHp);
        currentHp += healAmount;

        playerHpCell.textContent = currentHp;
        const hpInput = document.querySelector("input[type='hidden']#playerHp");
        if (hpInput) hpInput.value = currentHp;

        showMessage(`${magicName}！ HPが${healAmount}回復した！`, 1500);

        resetSelectableEnemies();

        setTimeout(() => {
            enemyAttack();
        }, 1500);

        return;
    }

    /* =====================
       攻撃魔法
    ===================== */
    if (magicType === "attack") {
        selectedMagic = {
            name: magicName,
            magicType: "attack"
        };

        resetSelectableEnemies();
        enableEnemySelection();

        showFixedMessage("敵を選択してください");
        return;
    }
}






/* =====================
   敵選択
===================== */
function enableEnemySelection() {
    if (!playerTurn) return; 
    document.querySelectorAll(".enemy").forEach(enemy => {
        const hp = parseInt(document.getElementById(`monster${enemy.dataset.monster}Hp`).value) || 0;
        if (hp > 0) {
            enemy.classList.add("selectable");
            enemy.style.cursor = "pointer";
            enemy.addEventListener("click", selectEnemy);
        }
    });
}

function resetSelectableEnemies() {
    document.querySelectorAll(".enemy").forEach(enemy => {
        enemy.classList.remove("selectable");
        enemy.style.cursor = "default";
        enemy.removeEventListener("click", selectEnemy);
    });
}

/* =====================
   敵クリック処理 (物理攻撃専用)
===================== */
function selectEnemy(event) {
    if (!playerTurn) return;
    playerTurn = false;

    const box = document.getElementById("messageWindow");
    box._fixed = false;

    const target = event.currentTarget;
    const idx = target.dataset.monster;

    const playerName = document.getElementById("playerName").textContent;
    const playerAtk  = parseInt(document.getElementById("playerTotalAtk")?.value) || 0;
    const playerWis  = parseInt(document.getElementById("playerWis")?.value) || 0;
    const monsterDef = parseInt(document.getElementById(`monster${idx}Def`)?.value) || 0;

    const hpInput = document.getElementById(`monster${idx}Hp`);
    let hp = parseInt(hpInput.value) || 0;

    // =====================
    // ダメージ計算
    // =====================
    let damage = 0;
    let messageText = "";

    if(selectedMagic && selectedMagic.magicType === "attack") {
        // 魔法攻撃
        damage = Math.max(1, playerWis);
        messageText = `${playerName}は${selectedMagic.name}を唱えた！ ${damage}のダメージ！`;
    } else {
        // 通常攻撃
        const baseDamage = playerAtk - monsterDef;
        const range = Math.max(0, Math.floor(baseDamage * 0.1));
        const randomShift = range > 0 ? Math.floor(Math.random() * (range*2 + 1)) - range : 0;

        damage = Math.max(1, baseDamage + randomShift);

        // クリティカル判定
        const isCritical = Math.random() < 0.03;
        if (isCritical) {
			// クリティカル倍率を 2〜2.5 のランダム値にする
			   const critMultiplier = 2 + Math.random() * 0.5; 
			   damage = Math.floor(damage * critMultiplier);
			   messageText = `${playerName}の攻撃！ 会心の一撃 ${damage}のダメージ！`;
			   console.log("クリティカルヒット！倍率:", critMultiplier.toFixed(2));      
		     } else {
          		 messageText = `${playerName}の攻撃！ ${damage}のダメージ！`;
        }
		
    }

	// =====================
	// HP更新
	// =====================
	hp = Math.max(0, hp - damage);
	hpInput.value = hp;

	// 敵名を更新（倒れたら消す）
	// 1秒後に消す
	const enemyNameBox = document.querySelector(`.monsterInfo .enemy[data-monster='${idx}']`);
	if (enemyNameBox && hp <= 0) {
	    setTimeout(() => {
	        enemyNameBox.textContent = ""; // 1秒遅れて敵名を消す
	    }, 600); // 1000ms = 1秒
	}




    // =====================
    // 攻撃アニメーション
    // =====================
    const container = document.querySelector(`.enemy-container[data-monster='${idx}']`);
    const img = container ? container.querySelector("img.monster") : null;
    const arrow = container ? container.querySelector(".arrow") : null;

    if (img) {
        img.classList.add("attack-blink");
        setTimeout(() => {
            img.classList.remove("attack-blink");
            if (hp <= 0) {
				if(!isLassBoss){
                img.style.display = "none";
				}
                if (arrow) arrow.style.display = "none";
            }
        }, 600);
    }

    // =====================
    // メッセージ表示（ここだけ）
    // =====================
    showMessage(messageText, 2500);

    resetSelectableEnemies();
    selectedMagic = null;

    // =====================
    // 全滅判定
    // =====================
    const allDefeated = [...document.querySelectorAll(".enemy")].every(enemy => {
        const i = enemy.dataset.monster;
        const v = parseInt(document.getElementById(`monster${i}Hp`).value) || 0;
        return v <= 0;
    });

    if (allDefeated) {
        setTimeout(handleVictory, 1500);
        return;
    }

    // 敵ターン
    setTimeout(enemyAttack, 2000);
}




/* =====================
   勝利処理
===================== */
function delay(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
}

async function handleVictory() {
    let obtainedItem = null;
    let obtainedIndex = null;
    let totalExp = 0;
    let totalMoney = 0;
    let moneyAmount = Number(document.getElementById('moneyAmount').value);

    const enemies = document.querySelectorAll(".enemy");

    let isBossDefeated = false; // ボス討伐判定

    for (const enemy of enemies) {
        const i = enemy.dataset.monster;
        const hpInput = document.getElementById(`monster${i}Hp`);
        if (!hpInput) continue;

        const monsterHp = parseInt(hpInput.value) || 0;
        if (monsterHp <= 0) {
            const expInput   = document.getElementById(`monster${i}Exp`);
            const moneyInput = document.getElementById(`monster${i}Money`);

            totalExp   += expInput   ? parseInt(expInput.value)   || 0 : 0;
            totalMoney += moneyInput ? parseInt(moneyInput.value) || 0 : 0;

            const itemIdInput = document.getElementById(`monster${i}ItemId`);
            if (itemIdInput && itemIdInput.value && !obtainedItem) {
                obtainedItem  = itemIdInput.value;
                obtainedIndex = i;
            }

            // ボスかどうか判定
            const isBoss = enemy.dataset.isBoss?.toLowerCase() === "true";
            if (isBoss) isBossDefeated = true;
        }
    }

    playerTurn = false;

    showMessage("全ての敵を倒した！ 勝利！", 2500);
    await delay(2500);

    showMessage(`獲得経験値：${totalExp} / 獲得ゴールド：${totalMoney}`, 3000);
    await delay(3000);

    // 現在の経験値・レベルの取得
    const playerExpInput = document.getElementById("playerExp");
    const playerNextLvlInput = document.getElementById("playerNextLvl");
    const playerLvlInput = document.getElementById("playerLvl");

    let playerExp = parseInt(playerExpInput?.value) || 0;
    const playerNextLvl = parseInt(playerNextLvlInput?.value) || 0;
    let playerLvl = parseInt(playerLvlInput?.value) || 1;

    const playerId = Number(document.getElementById("playerId").value);
    const expResult = await getExp(playerId, totalExp);

    if (expResult) {
        playerExp += totalExp;
        if (playerExpInput) playerExpInput.value = playerExp;

        if (playerNextLvl > 0 && playerExp >= playerNextLvl) {
            playerLvl += 1;
            if (playerLvlInput) playerLvlInput.value = playerLvl;

            showMessage(`レベルアップ！ レベル ${playerLvl} になった！`, 3000);
            await delay(3000);
        }
    }

    // --- アイテム処理 ---
    if (obtainedItem !== null && obtainedIndex !== null) {
        const itemName = document.getElementById(`monster${obtainedIndex}ItemName`).value;
        showMessage(`モンスターは${itemName}を落とした！`, 3000);
        await delay(3000);

        const itemResult = await updatePlayerItem(playerId, Number(obtainedItem));

        if (!itemResult.success) {
            showMessage(itemResult.message, 3000);
            await delay(3000);
        } else {
            showMessage(`${itemName}を手に入れた`, 2000);
            await delay(2000);
        }
    }

    moneyAmount += totalMoney;

    // --- プレイヤーデータ保存 ---
    try {
        await savePlayer();
        await updatePlayerMoney(playerId, moneyAmount);
    } catch(e) {
        console.error("DB保存エラー", e);
    }

	if (isLassBoss) {
	    // ラスボス画像を非表示にする
	    const bossContainer = document.querySelector(".enemy-container[data-is-boss='true']");
	    let bossImg = null; // ここでスコープを外に
	    if (bossContainer) {
	        bossImg = bossContainer.querySelector("img.monster");
	    }

	    // メッセージ表示
	    showMessage("よく我を倒した", 3000);
	    await delay(3000);

	    // 画像を消す
	    if (bossImg) {
	        bossImg.style.display = "none";
	    }

	    // エンディング画面に遷移
	    window.location.href = "/gameclear";
	} else {
	    window.location.href = "http://localhost:8080/dungeon/run";
	}

}



/* =====================
   敵攻撃処理
===================== */
/// 定数
const DEFENCE_MULTIPLIER = 1.1; // 防御時の防御力倍率

function enemyAttack(isDefending = false) {
    resetSelectableEnemies(); 

    const playerName = document.getElementById("playerName").textContent;
    const playerHpCell = document.getElementById("playerHp");
    const playerHpInput = document.querySelector("input[type='hidden']#playerHp") || document.getElementById("playerHp");
    
    let hp = parseInt(playerHpCell.textContent) || 0;

    // 生きている敵だけを抽出
    const enemies = Array.from(document.querySelectorAll(".enemy"))
        .filter(e => (parseInt(document.getElementById(`monster${e.dataset.monster}Hp`).value) || 0) > 0);

    // プレイヤー防御力取得
    let playerDef = parseInt(document.getElementById("playerTotalDef").value) || 0;
    if (isDefending) {
        playerDef = Math.floor(playerDef * DEFENCE_MULTIPLIER);
    }

    let index = 0;

    function next() {
        if (hp <= 0) return;
        if (index >= enemies.length) {
            playerTurn = true;
            backToMain();
            
            ["magicWindow", "itemWindow"].forEach(id => {
                const win = document.getElementById(id);
                if (win) win.style.display = "none";
            });
            return;
        }

        const enemy = enemies[index];
        const monsterIdx = enemy.dataset.monster;
        const container = document.querySelector(`.enemy-container[data-monster='${monsterIdx}']`);
        const img = container ? container.querySelector("img.monster") : null;

        // 攻撃アニメーション
        if (img) {
            img.classList.add('enemy-attack-blink');
            setTimeout(() => img.classList.remove('enemy-attack-blink'), 600);
        }

        const atk = parseInt(document.getElementById(`monster${monsterIdx}Atk`)?.value) || 1;
        const baseDamage = Math.floor(Math.random() * 3) + (atk - 1); 

        let damage;
        if (playerDef >= baseDamage) {
            damage = Math.random() < 0.5 ? 1 : 0;
        } else {
            damage = baseDamage - playerDef;
        }

        // HPに反映
        hp = Math.max(0, hp - damage);
        playerHpCell.textContent = hp;
        if (playerHpInput) playerHpInput.value = hp;

        const enemyName = enemy.textContent;

        // --- 死亡判定のメッセージ分割 ---
        if (hp <= 0) {
            playerTurn = false;
            
            // 1. まずダメージを表示
            showMessage(`${enemyName}の攻撃！ ${damage}のダメージ！`, 2500);

            // 2. 1.5秒後に「倒れた」を表示
            setTimeout(() => {
                showMessage(`${playerName}は倒れた...`, 3500);
            }, 1500);

            // 3. 合計3.5秒後にゲームオーバー画面へ遷移
            setTimeout(() => {
                const isLassBoss = document.getElementById(`monster${monsterIdx}IsLassBoss`)?.value === "true";
                const url = isLassBoss ? "/gameover?lastBoss=true" : "/gameover";
                window.location.href = url;
            }, 4500);   
            return; // next() の再帰呼び出しを止める
        }

        // 生きている場合は次の敵へ
        if (damage === 0) {
            showMessage(`${playerName}はダメージを受けない！`, 1500);
        } else {
            showMessage(`${enemyName}の攻撃！ ${damage}のダメージ！`, 1500);
        }

        index++;
        setTimeout(next, 1500);
    }

    next();
}



/* =====================
   防御
===================== */
function defence() {
    if (!playerTurn) return;
    playerTurn = false;
    resetSelectableEnemies();

    const playerName = document.getElementById("playerName").textContent;
    showMessage(`${playerName}は身を守っている。`, 1500);

    setTimeout(() => {
        // 防御フラグ true を渡す
        enemyAttack(true);
    }, 1500);
}

/* =====================
   アイテム
===================== */
function item() {
    if (!playerTurn) return;
    resetSelectableEnemies();
    document.getElementById("itemWindow").style.display = "flex";
    showMessage("使用するアイテムを選んでください");
}

async function useItem(dataset) {
    if (!playerTurn) return;
    playerTurn = false;

    const itemName   = dataset.itemName;
    const itemEffect = dataset.itemEffect;
    const itemValue  = parseInt(dataset.itemValue);
    const slotNo     = parseInt(dataset.slotNo);
    const playerId   = parseInt(document.getElementById("playerId").value);

    const playerHpCell = document.getElementById("playerHp");
    const playerMpCell = document.getElementById("playerMp");

    let currentHp = parseInt(playerHpCell.textContent) || 0;
    let currentMp = parseInt(playerMpCell.textContent) || 0;


    let message = `${itemName}を使った！`;

    if (itemEffect === "HEAL_HP") {
		const healAmount=Math.min(itemValue, parseInt(document.getElementById("playerMaxHp").value) -currentHp);
        currentHp += healAmount;
        playerHpCell.textContent = currentHp;
        message += ` HPが${healAmount}回復した！`;
    } else if (itemEffect === "HEAL_MP") {
        const healAmount=Math.min(itemValue, parseInt(document.getElementById("playerMaxMp").value) -currentMp);
        currentMp += healAmount;
        playerMpCell.textContent = currentMp;
        message += ` MPが${healAmount}回復した！`;
    }

    showMessage(message, 1500);

    try {
        const response = await fetch('/battle/usePlayerItem', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ player_id: playerId, slot_no: slotNo })
        });

        if (!response.ok) {
            console.error("アイテム使用送信失敗");
        } else {
            const resultText = await response.text();
            console.log("サーバー応答:", resultText);

            // ★ ここでアイテムウィンドウを最新状態に更新
            await refreshItemWindow();
        }
    } catch (error) {
        console.error("通信エラー:", error);
    }

    setTimeout(() => {
        enemyAttack();
    }, 1500);
}







function closeMagicWindow() {
    if (!playerTurn) return;
    document.getElementById("magicWindow").style.display = "none";
    resetSelectableEnemies();
    const box = document.getElementById("messageWindow");
    box._fixed = false;
    showMessage('', 0);
    backToMain();
}

function closeItemWindow() {
    if (!playerTurn) return;
    document.getElementById("itemWindow").style.display = "none";
    resetSelectableEnemies();
    const box = document.getElementById("messageWindow");
    box._fixed = false;
    showMessage('', 0);
    backToMain();
}

/* =====================
   メッセージ
===================== */
function showFixedMessage(text) {
    const box = document.getElementById("messageWindow");
    clearTimeout(box._timer);
    box.textContent = text;
    box._fixed = true;
}

function showMessage(text, duration = 1500) {
    const box = document.getElementById("messageWindow");
    if (box._fixed) return;
    box.textContent = text;
    clearTimeout(box._timer);
    if (duration > 0) {
        box._timer = setTimeout(() => box.textContent = "", duration);
    }
}

function parseIntSafe(value, defaultValue = 0) {
    const n = parseInt(value);
    return isNaN(n) ? defaultValue : n;
}

/* =====================
   プレイヤー情報保存
===================== */
async function savePlayer() {
    const player = {
        id: parseIntSafe(document.getElementById("playerId").value),
        name: document.getElementById("playerName").textContent.trim(),
        hp: parseIntSafe(document.getElementById("playerHp").textContent),
        mp: parseIntSafe(document.getElementById("playerMp").textContent),
        atk: parseIntSafe(document.getElementById("playerAtk").value),
        def: parseIntSafe(document.getElementById("playerDef").value),
        wis: parseIntSafe(document.getElementById("playerWis").value),
        spd: parseIntSafe(document.getElementById("playerSpd").value),
        luk: parseIntSafe(document.getElementById("playerLuk").value),
        lvl: parseIntSafe(document.getElementById("playerLvl").value),
        nextlvl: parseIntSafe(document.getElementById("playerNextLvl").value),
        maxHp: parseIntSafe(document.getElementById("playerMaxHp").value),
        maxMp: parseIntSafe(document.getElementById("playerMaxMp").value)
    };

    console.log("送信するPlayer:", player);

    try {
        const response = await fetch("/battle/updatePlayer", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(player)
        });

        if (!response.ok) {
            throw new Error("サーバーエラー: " + response.status);
        }

        console.log("保存成功");
    } catch (error) {
        console.error("保存失敗:", error);
    }
}

/* =====================
   お金情報保存
===================== */
async function updatePlayerMoney(playerId, amount) {
    try {
        const response = await fetch(`http://localhost:8080/player/updateAmount`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ playerId: playerId, amount: amount })
        });

        if (!response.ok) throw new Error("プレイヤーのゴールド更新に失敗しました");

        console.log("プレイヤーのゴールドをDBに保存しました");
    } catch (e) {
        console.error("DB保存エラー", e);
    }
}


/* =====================
   取得アイテム更新
===================== */
async function updatePlayerItem(playerId, itemId) {
    if (!playerId || !itemId) {
        console.error("playerId または itemId が不正です:", playerId, itemId);
        return { success: false, message: "playerId または itemId が不正です" };
    }

    const payload = { player_id: Number(playerId), item_id: Number(itemId) };

    try {
        const response = await fetch('/battle/updatePlayerItem', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });

        const resultText = await response.text();

        if (!response.ok) {
            return { success: false, message: resultText };
        }

        return { success: true, message: resultText };
    } catch (error) {
        console.error('通信エラー:', error);
        return { success: false, message: '通信エラーが発生しました' };
    }
}



/* =====================
   アイテム使用
===================== */
async function removeUsedItem(playerId, slotNo) {
    try {
        const response = await fetch('/battle/usePlayerItem', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                player_id: playerId,
                slot_no: slotNo
            })
        });

        if (!response.ok) {
            const text = await response.text();
            console.error("アイテム削除失敗:", text);
            return false;
        }

        console.log("アイテムスロットを空にしました");
        return true;

    } catch (error) {
        console.error("通信エラー:", error);
        return false;
    }
}

async function refreshItemWindow() {
    const playerId = parseInt(document.getElementById("playerId").value);
    console.log("refreshItemWindow: playerId =", playerId);

    try {
        const response = await fetch(`/battle/getPlayerItems`, {
            method: 'POST', 
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ player_id: playerId })
        });
        console.log("fetch完了", response);

        if (!response.ok) throw new Error("アイテム取得失敗: " + response.status);

        const data = await response.json();
        console.log("取得アイテム:", data);

        const items = data.items;
        const itemContainer = document.getElementById("itemWindow");
        itemContainer.innerHTML = ""; // 前回内容をクリア

        // 空じゃないアイテムだけ表示
        items.forEach(playerItem => {
            if (playerItem.item != null) { // <- item が null ならスキップ
                const btn = document.createElement("div");
                btn.className = "itemButton"; // CSS統一
                btn.textContent = playerItem.item.name; // ここを playerItem.item.name に修正
                btn.title = `${playerItem.item.effect} : ${playerItem.item.value}`;
                
                btn.addEventListener("click", () => {
                    useItem({
                        itemName: playerItem.item.name,
                        itemEffect: playerItem.item.effect,
                        itemValue: playerItem.item.value,
                        slotNo: playerItem.slotNo,
                        itemId: playerItem.itemId
                    });
                });

                itemContainer.appendChild(btn);
            }
        });

        // --------------------------
        // 「もどる」ボタンを追加
        // --------------------------
        const backBtn = document.createElement("div");
        backBtn.className = "itemButton";
        backBtn.textContent = "もどる";
        backBtn.addEventListener("click", () => {
            console.log("もどるボタン押された");
            backToMain();
        });
        itemContainer.appendChild(backBtn);

        // アイテムウィンドウを表示
        itemContainer.style.display = "flex";

    } catch (error) {
        console.error("アイテム更新エラー:", error);
    }
}

/* =====================
   経験値をDBにおくる
===================== */
async function getExp(playerId, exp) {
    try {
        // fetch で POST
        const response = await fetch('/battle/getExp', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json', // JSONを送る
            },
            body: JSON.stringify({
                player_id: playerId,
                exp: exp
            })
        });

        if (!response.ok) {
            // HTTP 400/500系のエラーをキャッチ
            throw new Error(`HTTP error! status: ${response.status}`);
        }

        // レスポンスを JSON として取得
        const data = await response.json();
        console.log('EXP取得結果:', data);

        return data; // 必要なら呼び出し元で利用

    } catch (error) {
        console.error('EXP取得失敗:', error);
        return null;
    }
}
