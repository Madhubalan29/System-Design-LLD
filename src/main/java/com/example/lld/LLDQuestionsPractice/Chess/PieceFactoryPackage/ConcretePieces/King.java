package com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces;

import com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.ConcreteMovementStrategies.KingMovementStrategies;
import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.Piece;

public class King extends Piece {
    public King(boolean isWhitePiece) {
        super(isWhitePiece,new KingMovementStrategies());
    }
}
