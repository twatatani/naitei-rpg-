import DungeonAPI from "./DungeonAPI.js";

export default class ChestController {

  constructor(containerSelector) {
    this.container = document.querySelector(containerSelector);
  }

  openByPlayer(px, py, offsetX, offsetY) {
    const dirs = [
      { x: px, y: py },
      { x: px + 1, y: py },
      { x: px - 1, y: py },
      { x: px, y: py + 1 },
      { x: px, y: py - 1 }
    ];

    for (const d of dirs) {
      const chest = this.container.querySelector(
        `.treasure[data-x="${d.x}"][data-y="${d.y}"]`
      );

      if (chest) {
        const gx = d.x + offsetX;
        const gy = d.y + offsetY;

        DungeonAPI.openChest(gx, gy).then(res => {
          alert(res.message);

          if (res.opened) {
            // ★ 成功時のみ再描画
            window.dispatchEvent(new Event("chest-opened"));
          }
        });

        return true;
      }
    }
    return false;
  }
}
