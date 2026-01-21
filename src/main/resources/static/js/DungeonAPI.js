export default class DungeonAPI {

  static move(dir, rangeX, rangeY) {
    return fetch(`/dungeon/moveJson?dir=${dir}&rangeX=${rangeX}&rangeY=${rangeY}`)
      .then(res => res.json());
  }

  static openChest(x, y) {
    return fetch(`/dungeon/openChest?x=${x}&y=${y}`)
      .then(res => res.json()); // ★ JSON
  }

  static nextFloor() {
    return fetch("/dungeon/nextFloor");
  }
}
