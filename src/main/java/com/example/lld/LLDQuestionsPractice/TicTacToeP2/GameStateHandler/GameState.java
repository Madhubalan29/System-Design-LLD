package com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler;

import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Player;

public interface GameState {
    void next(GameContext gamecontext, Player player, boolean hasWon);
    boolean isGameOver();
}
