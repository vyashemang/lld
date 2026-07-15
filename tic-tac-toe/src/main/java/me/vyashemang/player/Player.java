package me.vyashemang.player;

import me.vyashemang.cell.Cell;

public class Player {
    String name;
    Cell cellType;

    public Player(String name, Cell cellType) {
        this.name = name;
        this.cellType = cellType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Cell getCellType() {
        return cellType;
    }

    public void setCellType(Cell cellType) {
        this.cellType = cellType;
    }
}
