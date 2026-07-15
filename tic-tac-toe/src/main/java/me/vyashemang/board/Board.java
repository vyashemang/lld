package me.vyashemang.board;

import me.vyashemang.cell.Cell;

public class Board {
    int size;
    Cell[][] board;

    public Board(int size) {
        this.size = size;
        board = new Cell[size][size];
    }

    public int getSize() {
        return size;
    }

    public Cell[][] getBoard() {
        return board;
    }

    public boolean getFreeCells() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == null){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean addAtPosition(int x, int y, Cell cell) {
        if (board[x][y] != null) {
            return false;
        }
        board[x][y] = cell;
        return true;
    }

    public void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] != null) {
                    System.out.print(board[i][j].getCellType().name() + "  ");
                } else {
                    System.out.print("  ");
                }
                System.out.print(" | ");
            }
            System.out.println();
        }
    }
}
