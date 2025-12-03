package model;

public class Ship {
    private int size;
    private boolean[] hits;
    private int x, y;
    private boolean horizontal;

    public Ship(int size, int x, int y, boolean horizontal) {
        this.size = size;
        this.x = x;
        this.y = y;
        this.horizontal = horizontal;
        this.hits = new boolean[size];
    }

    public boolean isSunk() {
        for (boolean hit : hits) {
            if (!hit) return false;
        }
        return true;
    }

    public boolean hit(int hitX, int hitY) {
        if (horizontal) {
            if (hitY == y && hitX >= x && hitX < x + size) {
                hits[hitX - x] = true;
                return true;
            }
        } else {
            if (hitX == x && hitY >= y && hitY < y + size) {
                hits[hitY - y] = true;
                return true;
            }
        }
        return false;
    }

    public boolean overlaps(Ship other) {
        for (int i = 0; i < size; i++) {
            int currX = horizontal ? x + i : x;
            int currY = horizontal ? y : y + i;

            for (int j = 0; j < other.size; j++) {
                int otherX = other.horizontal ? other.x + j : other.x;
                int otherY = other.horizontal ? other.y : other.y + j;

                if (Math.abs(currX - otherX) <= 1 && Math.abs(currY - otherY) <= 1) {
                    return true;
                }
            }
        }
        return false;
    }


    public int getSize() { return size; }
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isHorizontal() { return horizontal; }
    public boolean[] getHits() { return hits; }
}