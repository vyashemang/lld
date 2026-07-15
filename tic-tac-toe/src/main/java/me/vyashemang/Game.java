package me.vyashemang;

import me.vyashemang.board.Board;
import me.vyashemang.cell.Cell;
import me.vyashemang.cell.CellO;
import me.vyashemang.cell.CellType;
import me.vyashemang.cell.CellX;
import me.vyashemang.player.Player;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class Game {
    Deque<Player> players;
    public Board gameboard;
    Game() {
        players = new LinkedList<>();
        CellX cellX = new CellX();
        CellO cellO = new CellO();

        players.add(new Player("p1", cellO));
        players.add(new Player("p2", cellX));

        gameboard = new Board(3);
    }

    public String startGame(){

        boolean isWinner = true;
        while(isWinner){
            Player playerturn = players.removeFirst();
            gameboard.printBoard();
            boolean freeCells = gameboard.getFreeCells();
            if(!freeCells){
                isWinner = false;
                continue;
            }

            System.out.print("Player " + playerturn.getName() + " Enter Position");
            Scanner inputScanner = new Scanner(System.in);
            String s = inputScanner.nextLine();
            String[] values = s.split(",");
            int inputRow = Integer.valueOf(values[0].trim());
            int inputColumn = Integer.valueOf(values[1].trim());

            boolean isValidPosition = gameboard.addAtPosition(inputRow,inputColumn,playerturn.getCellType());

            if(!isValidPosition){
                System.out.print("Please Enter valid Position\n");
                players.addFirst(playerturn);
                continue;
            }
            players.addLast(playerturn);

            boolean iswinner = isWinner(inputRow,inputColumn,playerturn.getCellType().getCellType());
            if(iswinner){
                return playerturn.getName();
            }
        }
        return "Match Tie";
    }

    public boolean isWinner(int row, int column, CellType cellType){
        boolean isrow = true;
        boolean isColumn = true;
        boolean isDiagonal = true;
        boolean isAntiDiagonal = true;
        for(int i = 0;i<gameboard.getSize();i++){
            if(gameboard.getBoard()[row][i] == null || gameboard.getBoard()[row][i].getCellType() != cellType){
                isrow = false;
            }
        }
        for(int i = 0;i<gameboard.getSize();i++){
            if(gameboard.getBoard()[i][column] == null || gameboard.getBoard()[i][column].getCellType() != cellType){
                isColumn = false;
            }
        }
        for(int i = 0,j=0;i<gameboard.getSize();i++,j++){
            if(gameboard.getBoard()[i][j] == null || gameboard.getBoard()[i][j].getCellType() != cellType){
                isDiagonal = false;
            }
        }
        for(int i = 0,j= gameboard.getSize()-1;i< gameboard.getSize();i++,j--){
            if(gameboard.getBoard()[i][j] == null || gameboard.getBoard()[i][j].getCellType() != cellType){
                isAntiDiagonal = false;
            }
        }
        return isrow || isColumn || isDiagonal || isAntiDiagonal;
    }

}
