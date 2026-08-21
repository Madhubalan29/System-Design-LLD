package com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy;


import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Enums.Symbol;

public class Board {
    private final int rows;
    private final int cols;
    private Symbol[][] board;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.board = new Symbol[rows][cols];

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                board[i][j] = Symbol.EMPTY;
            }
        }

    }

    public boolean isValidMove(Position position){
        if (position == null) return false;
        int r = position.getRow();
        int c = position.getCol();
        if (r < 0 || r >= rows || c < 0 || c >= cols) return false;
        return board[r][c] == Symbol.EMPTY;

    }

    
    
}

