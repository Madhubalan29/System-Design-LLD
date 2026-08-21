package com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces;

import com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.ConcreteMovementStrategies.BishopMovementStrategies;
import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.Piece;

public class Bishop extends Piece {
    public Bishop(boolean isWhitePiece) {
        super(isWhitePiece, new BishopMovementStrategies());
    }
}
