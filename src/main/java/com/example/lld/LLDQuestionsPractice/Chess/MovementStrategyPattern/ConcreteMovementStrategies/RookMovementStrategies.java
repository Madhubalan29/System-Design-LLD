package com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.ConcreteMovementStrategies;

import com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern.MovementStrategy;
import com.example.lld.LLDQuestionsPractice.Chess.UtilityClasses.Cell;

public class RookMovementStrategies implements MovementStrategy {

   @Override
    public boolean canMove(Cell from, Cell to) {
        // Check if the move is one square in any direction
        int rowDiff = Math.abs(from.getRow() - to.getRow());
        int colDiff = Math.abs(from.getCol() - to.getCol());
       return from.getRow() == to.getRow() || from.getCol() == to.getCol();
    }
    
}
