export default class PlayerController {
  constructor(onMove, onOpenChest, isLocked) {
    this.onMove = onMove;
    this.onOpenChest = onOpenChest;
    this.isLocked = isLocked;
    this.bindKeys();
  }

  bindKeys() {
    document.addEventListener("keydown", e => {
      if (this.isLocked()) return; // ★ 完全ロック

      const key = e.key.toLowerCase();

      if (key === "e" || key === " ") {
        this.onOpenChest();
        return;
      }

      const dirMap = {
        arrowup: "up", w: "up",
        arrowdown: "down", s: "down",
        arrowleft: "left", a: "left",
        arrowright: "right", d: "right"
      };

      const dir = dirMap[key];
      if (dir) this.onMove(dir);
    });
  }
}
