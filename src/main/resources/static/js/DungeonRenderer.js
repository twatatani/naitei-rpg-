export default class DungeonRenderer {
  constructor(containerSelector) {
    this.dungeon = document.querySelector(containerSelector);
  }

  render(map, playerX, playerY, enemies, chests) {
    this.dungeon.innerHTML = "";
    const rows = map.length;
    const cols = map[0].length;

    // タイルサイズを計算（画面に収まるように）
    const tileSize = Math.max(window.innerWidth / cols, window.innerHeight / rows);
    this.dungeon.style.gridTemplateColumns = `repeat(${cols}, ${tileSize}px)`;
    this.dungeon.style.gridTemplateRows = `repeat(${rows}, ${tileSize}px)`;

    for (let y = 0; y < rows; y++) {
      for (let x = 0; x < cols; x++) {
        const div = document.createElement("div");
        div.dataset.x = x;
        div.dataset.y = y;
        div.style.position = "relative";

        const cell = map[y][x];
        div.classList.add(
          cell === 0 ? "wall" :
          cell === 1 ? "floor" :
          cell === 2 ? "entrance" :
          cell === 3 ? "exit" :
          cell === 4 ? "treasure" : "wall"
        );

        // 宝箱の開閉状態
        if (cell === 4) {
          const chest = chests.find(c => c.x === x && c.y === y);
          if (chest && chest.opened) div.classList.add("opened");
        }

        // プレイヤー描画
        if (x === playerX && y === playerY) div.classList.add("player");

        // 敵描画
        const enemy = enemies.find(e => e.x === x && e.y === y);
        if (enemy) {
          div.classList.remove("enemy", "boss");

          // ボス判定（type 999 はボス）
          if (Number(enemy.type) === 4) {
            // ボスは左端タイルにだけクラスを付与
            if (!enemies.some(e2 => e2.type === 4 && e2.x < x && e2.y === y)) {
              div.classList.add("boss");
            }
          } else {
            div.classList.add("enemy");
          }
        }

        this.dungeon.appendChild(div);
      }
    }
  }
}
