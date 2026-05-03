package com.example.lld.LLDQuestionsPractice.TicTacToe;

public interface GameState {
    void next ( GameContext context, Player player,boolean hasWon);
    boolean isGameOver();
}
