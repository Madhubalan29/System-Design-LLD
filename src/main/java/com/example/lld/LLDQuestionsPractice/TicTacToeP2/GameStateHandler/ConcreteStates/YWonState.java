package com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.ConcreteStates;

import com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.GameContext;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.GameState;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Player;

public class YWonState implements GameState {
    
    public void next(GameContext gameContext, Player player,boolean hasWon){}

    public boolean isGameOver(){
        return true;
    }
    
}
