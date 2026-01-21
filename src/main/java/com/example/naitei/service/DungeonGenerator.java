package com.example.naitei.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class DungeonGenerator {
    private Random rand = new Random();

    public int[][] generate(int size, int roomCount) {
        int[][] layout = new int[size][size];
        for (int y = 0; y < size; y++) Arrays.fill(layout[y], 0);

        List<Room> rooms = new ArrayList<>();

        for (int i = 0; i < roomCount; i++) {
            int w = rand.nextInt(6) + 4;
            int h = rand.nextInt(6) + 4;
            int x = rand.nextInt(size - w - 1);
            int y = rand.nextInt(size - h - 1);

            Room room = new Room(x, y, w, h);
            rooms.add(room);

            for (int ry = y; ry < y + h; ry++)
                for (int rx = x; rx < x + w; rx++)
                    layout[ry][rx] = 1;
        }

        for (int i = 1; i < rooms.size(); i++)
            connect(layout, rooms.get(i-1).centerX(), rooms.get(i-1).centerY(),
                    rooms.get(i).centerX(), rooms.get(i).centerY());

        Room start = rooms.get(0);
        Room end = rooms.get(rooms.size() - 1);
        layout[start.centerY()][start.centerX()] = 2;
        layout[end.centerY()][end.centerX()] = 3;

        return layout;
    }

    private void connect(int[][] layout, int x1, int y1, int x2, int y2) {
        int x = x1, y = y1;
        boolean hFirst = rand.nextBoolean();
        if (hFirst) {
            while (x != x2) { layout[y][x] = 1; x += (x2 > x ? 1 : -1); }
            while (y != y2) { layout[y][x] = 1; y += (y2 > y ? 1 : -1); }
        } else {
            while (y != y2) { layout[y][x] = 1; y += (y2 > y ? 1 : -1); }
            while (x != x2) { layout[y][x] = 1; x += (x2 > x ? 1 : -1); }
        }
    }

    static class Room {
        int x, y, w, h;
        Room(int x, int y, int w, int h) { this.x=x; this.y=y; this.w=w; this.h=h; }
        int centerX() { return x + w/2; }
        int centerY() { return y + h/2; }
    }
}
