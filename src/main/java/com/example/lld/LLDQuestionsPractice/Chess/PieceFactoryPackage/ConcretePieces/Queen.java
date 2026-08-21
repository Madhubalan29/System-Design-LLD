package com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces;

import com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.ConcreteMovementStrategies.QueenMovementStrategies;
import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.Piece;

public class Queen extends Piece {
    public Queen(boolean isWhitePiece) {
        super(isWhitePiece, new QueenMovementStrategies());
    }
    
}
