package com.example.lld.LLDQuestionsPractice.chess.Utility;

import com.example.lld.LLDQuestionsPractice.chess.PieceFactory.Piece;

public class Cell {
    private int row;
    private int col;
    private Piece piece;
    
    public Cell(int row,int col,Piece piece){
        this.row=row;
        this.col=col;
        this.piece=piece;
    }
}
