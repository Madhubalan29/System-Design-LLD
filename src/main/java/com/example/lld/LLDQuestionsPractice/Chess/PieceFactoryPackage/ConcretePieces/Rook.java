package com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces;

import com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.ConcreteMovementStrategies.RookMovementStrategies;
import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.Piece;

public class Rook extends Piece {
    public Rook(boolean isWhitePiece) {
        super(isWhitePiece, new RookMovementStrategies());
    }
}
