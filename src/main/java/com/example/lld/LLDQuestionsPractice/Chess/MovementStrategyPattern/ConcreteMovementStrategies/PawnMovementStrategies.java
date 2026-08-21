package com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.ConcreteMovementStrategies;

import com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.MovementStrategy;
import com.example.lld.LLDQuestionsPractice.Chess.UtilityClasses.Cell;

public class PawnMovementStrategies implements MovementStrategy {
    @Override
    public boolean canMove(Cell from, Cell to) {
        int rowDiff = to.getRow() - from.getRow();
        int colDiff = Math.abs(to.getCol() - from.getCol());
        // Assuming white pieces move upwards and black pieces move downwards
        if (from.getPiece().isWhitePiece()   ) {
            return (rowDiff == 1 && colDiff == 0) || (rowDiff == 2 && colDiff == 0 && from.getRow() == 1);
        } else {
            return (rowDiff == -1 && colDiff == 0) || (rowDiff == -2 && colDiff == 0 && from.getRow() == 6);
        }
    }
    
}
