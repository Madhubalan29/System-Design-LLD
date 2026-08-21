package com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage;

import com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.MovementStrategy;

public abstract class Piece {
    private boolean isWhitePiece;
    private boolean killed;
    private MovementStrategy movementStrategy;
    public Piece(boolean isWhitePiece, MovementStrategy movementStrategy) {
        this.isWhitePiece = isWhitePiece;
        this.movementStrategy = movementStrategy;
        this.killed = false;
    }
    public boolean isWhitePiece() {
        return isWhitePiece;
    }
    
}
