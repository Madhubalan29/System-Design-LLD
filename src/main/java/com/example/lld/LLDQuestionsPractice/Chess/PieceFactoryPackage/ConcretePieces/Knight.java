package com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces;

import com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.ConcreteMovementStrategies.KnightMovementStrategies;
import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.Piece;

public class Knight extends Piece {
    public Knight(boolean isWhitePiece) {
        super(isWhitePiece, new KnightMovementStrategies());
    }
}
