package com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler;

import com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.ConcreteStates.XTurnState;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Player;

public class GameContext {
    private GameState gameState;
    public GameContext(){
        this.gameState= new XTurnState();
    } 
    public void setState(GameState gamestate){
        this.gameState=gamestate;

    }

    public void next(Player player, boolean hasWon) {
        gameState.next(this, player , hasWon);
    }

    public boolean isGameOver() {
        return gameState.isGameOver();
    }
    public GameState getState(){
        return this.gameState;
    }
}
