package model;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private static final int SIZE = 10;
    private List<Ship> ships;
    private boolean[][] shots;

    public Board() {
        this.ships = new ArrayList<>();
        this.shots = new boolean[SIZE][SIZE];
        placeShips();
    }

    private void placeShips() {
        int[] shipSizes = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};
        
        for (int size : shipSizes) {
            Ship ship;
            int attempts = 0;
            do {
                int x = (int) (Math.random() * (SIZE - (size - 1)));
                int y = (int) (Math.random() * (SIZE - (size - 1)));
                boolean horizontal = Math.random() < 0.5;
                ship = new Ship(size, x, y, horizontal);
                attempts++;
            } while (!canPlaceShip(ship) && attempts < 100);
            
            if (attempts < 100) {
                ships.add(ship);
            }
        }
    }

    private boolean canPlaceShip(Ship newShip) {
        for (Ship existingShip : ships) {
            if (newShip.overlaps(existingShip)) {
                return false;
            }
        }
        return true;
    }

    public ShotResult shoot(int x, int y) {
        if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) {
            return ShotResult.INVALID;
        }
        
        if (shots[x][y]) {
            return ShotResult.ALREADY_SHOT;
        }

        shots[x][y] = true;
        
        for (Ship ship : ships) {
            if (ship.hit(x, y)) {
                if (ship.isSunk()) {
                    return ShotResult.SUNK;
                }
                return ShotResult.HIT;
            }
        }
        return ShotResult.MISS;
    }

    public boolean allShipsSunk() {
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true;
    }

    public int getRemainingShips() {
        int count = 0;
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                count++;
            }
        }
        return count;
    }


    public List<Ship> getShips() { return new ArrayList<>(ships); }
    public boolean[][] getShots() { return shots.clone(); }
    public int getSize() { return SIZE; }
    public int getTotalShips() { return ships.size(); }

    public enum ShotResult {
        HIT, MISS, SUNK, INVALID, ALREADY_SHOT
    }
}