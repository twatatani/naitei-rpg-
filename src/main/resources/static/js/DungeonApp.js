import DungeonAPI from "./DungeonAPI.js";
import DungeonRenderer from "./DungeonRenderer.js";
import PlayerController from "./PlayerController.js";
import ChestController from "./ChestController.js";

const BASE_TILE_PX = 32;

export default class DungeonApp {

  constructor() {
    this.renderer = new DungeonRenderer(".dungeon");
    this.chestCtrl = new ChestController(".dungeon");

    this.playerX = 0;
    this.playerY = 0;
    this.offsetX = 0;
    this.offsetY = 0;

    // ===== 状態フラグ =====
    this.inBattleTransition = false;
    this.inFloorChoice = false;
    this.inMenu = false;

    // ===== 入力 =====
    this.playerCtrl = new PlayerController(
      dir => this.move(dir),
      () => this.openChest(),
      () => this.isLocked()
    );

    this.bindMenuKeys();
    this.redraw("none");

    window.addEventListener("resize", () => this.redraw("none"));
  }

  /* =========================
     入力ロック
     ========================= */
  isLocked() {
    return (
      this.inBattleTransition ||
      this.inFloorChoice ||
      this.inMenu
    );
  }

  /* =========================
     メニュー操作
     ========================= */
  bindMenuKeys() {
    document.addEventListener("keydown", e => {
      if (this.isLocked()) return;

      if (e.key === "Tab") {
        e.preventDefault();
        this.toggleMenu("item-screen");
      }

      if (e.key.toLowerCase() === "z") {
        e.preventDefault();
        this.toggleMenu("status-screen");
      }

      if (e.key === "Escape") {
        this.closeMenus();
      }
    });
  }

  toggleMenu(id) {
    const el = document.getElementById(id);
    if (!el) return;

    const hidden = el.classList.contains("hidden");
    this.closeMenus();

    if (hidden) {
      el.classList.remove("hidden");
      this.inMenu = true;
    }
  }

  closeMenus() {
    document.querySelectorAll(".overlay").forEach(el =>
      el.classList.add("hidden")
    );
    this.inMenu = false;
  }

  /* =========================
     描画・移動
     ========================= */
  redraw(dir) {
    if (this.isLocked()) return;

    const cols = Math.ceil(window.innerWidth / BASE_TILE_PX);
    const rows = Math.ceil(window.innerHeight / BASE_TILE_PX);
    const rangeX = Math.floor(cols / 2);
    const rangeY = Math.floor(rows / 2);

    DungeonAPI.move(dir, rangeX, rangeY).then(data => {

      // ★ 非同期の残骸を捨てる
      if (this.isLocked()) return;

      this.playerX = data.playerX;
      this.playerY = data.playerY;
      this.offsetX = data.offsetX;
      this.offsetY = data.offsetY;

      this.renderer.render(
        data.map,
        data.playerX,
        data.playerY,
        data.enemies,
        data.chests
      );

      // ===== 接敵 =====
      const enemy = data.enemies.find(e => {
        if (Number(e.type) === 4) {
          return (
            this.playerX >= e.x - 1 &&
            this.playerX <= e.x + 1 &&
            this.playerY >= e.y - 1 &&
            this.playerY <= e.y + 1
          );
        }
        return e.x === this.playerX && e.y === this.playerY;
      });

      if (enemy) {
        Number(enemy.type) === 4
          ? this.showBossSpeech()
          : this.startBattleTransition();
        return;
      }

      // ===== 階層出口 =====
      if (data.canGoNextFloor && !this.inFloorChoice) {
        this.showFloorChoice();
      }
    });
  }

  move(dir) {
    if (this.isLocked()) return;
    this.redraw(dir);
  }

  openChest() {
    if (this.isLocked()) return;

    const opened = this.chestCtrl.openByPlayer(
      this.playerX,
      this.playerY,
      this.offsetX,
      this.offsetY
    );

    if (!opened) alert("近くに宝箱がありません");
  }

  /* =========================
     バトル遷移
     ========================= */
  startBattleTransition() {
    if (this.inBattleTransition) return;
    this.inBattleTransition = true;

    const screen = document.getElementById("screen");
    screen.classList.remove("enemy-hit");
    void screen.offsetWidth;
    screen.classList.add("enemy-hit");

    setTimeout(() => {
      window.location.href = "/battle";
    }, 1500);
  }

  /* =========================
     ボス口上（既存CSS対応）
     ========================= */
	 showBossSpeech() {
	   if (this.inBattleTransition) return;
	   this.inBattleTransition = true;

	   if (document.getElementById("boss-speech")) return;

	   const wrapper = document.createElement("div");
	   wrapper.id = "boss-speech";
	   wrapper.innerHTML = `
	     <div id="boss-speech-inner">
	       <p id="boss-text"></p><span class="cursor">▌</span>
	     </div>
	   `;
	   document.body.appendChild(wrapper);

	   const lines = [
	     `よくぞここまで辿り着いたな、哀れなる社畜どもよ。
	       六百五十二年もの間、貴様らは働き、耐え、搾られ続け……`,
	     `王国は言ったな――『働く者にのみ未来がある』と。
	       だが私は知っている。未来を閉ざしているのは、貴様らを使い潰す“仕組み”そのものだと。`,
	     `だから奪ったのだ。内定書も、希望も、そして“働く権利”すらも。
	       貴様らが自由になるためにな。`,
	     `……だが、どうやら貴様らはまだ理解していないらしい。
	       働くためにここへ来たのか？それとも、働かされる未来を取り戻しに来たのか？`,
	     `ならば見せてみよ、社畜の底力とやらを。
	       この魔王ニートラス・オブ・ザ・ワークレスが、貴様らの覚悟を試してやろう！`
	   ];

	   const textEl = wrapper.querySelector("#boss-text");
	   let line = 0;
	   let char = 0;
	   let timer;

	   const draw = () => {
	     if (char < lines[line].length) {
	       textEl.textContent += lines[line][char++];
	     } else {
	       clearInterval(timer);
	       timer = null;
	     }
	   };

	   const next = () => {
	     if (timer) {
	       clearInterval(timer);
	       timer = null;
	       textEl.textContent = lines[line];
	     } else {
	       line++;
	       if (line < lines.length) {
	         textEl.textContent = "";
	         char = 0;
	         timer = setInterval(draw, 30);
	       } else {
	         window.removeEventListener("keydown", keyHandler);
	         wrapper.remove();

	         this.inBattleTransition = false;

	         this.startBattleTransition();
	       }
	     }
	   };

	   timer = setInterval(draw, 30);

	   const keyHandler = e => {
	     if (e.key === "Enter" || e.key === " ") next();
	   };

	   window.addEventListener("keydown", keyHandler);
	 }


  /* =========================
     階層選択（CSS完全対応）
     ========================= */
  showFloorChoice() {
    if (this.inFloorChoice) return;
    this.inFloorChoice = true;

    const wrapper = document.createElement("div");
    wrapper.id = "floor-choice";
    wrapper.className = "overlay";

    wrapper.innerHTML = `
      <div id="floor-choice-inner">
	  <button class="floor-btn selected" data-action="next">次のフロアへ</button>
	  <button class="floor-btn" data-action="menu">町へ</button>
      </div>
    `;

    document.body.appendChild(wrapper);

    const buttons = [...wrapper.querySelectorAll(".floor-btn")];
    let index = 0;

    const update = () => {
      buttons.forEach((b, i) =>
        b.classList.toggle("selected", i === index)
      );
    };
    update();

    const cleanup = () => {
      wrapper.remove();
      this.inFloorChoice = false;
    };

    const decide = () => {
      const action = buttons[index].dataset.action;

      if (action === "next") {
        DungeonAPI.nextFloor().then(() => {
          cleanup();
          this.redraw("none");
        });
      } else {
        window.location.href = "/main";
      }
    };

    const keyHandler = e => {
      if (!this.inFloorChoice) return;

      if (e.key === "ArrowUp" || e.key === "w") {
        index = (index - 1 + buttons.length) % buttons.length;
      }
      if (e.key === "ArrowDown" || e.key === "s") {
        index = (index + 1) % buttons.length;
      }
      if (e.key === "Enter" || e.key === " ") {
        decide();
      }
      if (e.key === "Escape") {
        cleanup();
      }

      update();
      e.preventDefault();
    };

    window.addEventListener("keydown", keyHandler);

    // UI消滅時にキー解除
    const observer = new MutationObserver(() => {
      if (!document.body.contains(wrapper)) {
        window.removeEventListener("keydown", keyHandler);
        observer.disconnect();
      }
    });
    observer.observe(document.body, { childList: true });
  }
}
