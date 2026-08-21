package com.example.lld.LLDQuestionsPractice.Chess.UtilityClasses;

import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.PieceFactory;

public class Board {
    private Cell[][] board;
    private static Board instance;
    private Board() {
       initializeBoard();
    }

    public Cell getCell(int row, int col) {
        return this.board[row][col];
    }

    public static Board getInstance() {
        if(instance == null) {
            instance = new Board();
        }
        return instance;
    }
     private void initializeBoard() {
        board = new Cell[8][8];
        // Setting White Pieces using PieceFactory
        setPieceRow(0, true);
        setPawnRow(1, 8, true);
        // Setting Black Pieces using PieceFactory
        setPieceRow(7, false);
        setPawnRow(6, 8, false);
        // Defining rest of the cells having no pieces
        for (int row = 2; row < 6; row++) {
            for (int col = 0; col < 8; col++) {
                board[row][col] = new Cell(row, col, null);
            }
        }
    }
    private void setPieceRow(int row, boolean isWhite) {
        board[row][0] = new Cell(row, 0, PieceFactory.createPiece("rook", isWhite));
        board[row][1] =
                new Cell(row, 1, PieceFactory.createPiece("knight", isWhite));
        board[row][2] =
                new Cell(row, 2, PieceFactory.createPiece("bishop", isWhite));
        board[row][3] =
                new Cell(row, 3, PieceFactory.createPiece("queen", isWhite));
        board[row][4] = new Cell(row, 4, PieceFactory.createPiece("king", isWhite));
        board[row][5] =
                new Cell(row, 5, PieceFactory.createPiece("bishop", isWhite));
        board[row][6] =
                new Cell(row, 6, PieceFactory.createPiece("knight", isWhite));
        board[row][7] = new Cell(row, 7, PieceFactory.createPiece("rook", isWhite));
    }
     private void setPawnRow(int row, int rows, boolean isWhite) {
        for (int j = 0; j < rows; j++) {
            board[row][j] =
                    new Cell(row, j, PieceFactory.createPiece("pawn", isWhite));
        }
    }
    public void displayBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print("[" + board[i][j].getRow() + "," + board[i][j].getCol() + "] ");
            }
            System.out.println();
        }
    }
}
