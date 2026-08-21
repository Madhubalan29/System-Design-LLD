package com.example.lld.LLDQuestionsPractice.TicTacToeP2.PlayerStrategy;

import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Board;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Position;

public interface PlayerStrategy {
    Position makeMove(Board board);
    
}
