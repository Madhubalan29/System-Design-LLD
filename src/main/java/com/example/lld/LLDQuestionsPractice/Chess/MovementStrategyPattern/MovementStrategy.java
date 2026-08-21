package com.example.lld.LLDQuestionsPractice.Chess.MovementStrategyPattern;

import com.example.lld.LLDQuestionsPractice.Chess.UtilityClasses.Cell;

public interface MovementStrategy {
    boolean canMove(Cell from, Cell to);
}
