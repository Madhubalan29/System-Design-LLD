package com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.ConcreteMovementStrategies;

import com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.MovementStrategy;
import com.example.lld.LLDQuestionsPractice.Chess.UtilityClasses.Cell;

public class QueenMovementStrategies implements  MovementStrategy {
    @Override
    public boolean canMove(Cell from, Cell to) {
        int rowDiff = Math.abs(from.getRow() - to.getRow());
        int colDiff = Math.abs(from.getCol() - to.getCol());
        return rowDiff == colDiff || from.getRow() == to.getRow() || from.getCol() == to.getCol();
    }
    
}
