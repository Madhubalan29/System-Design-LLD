package com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.ConcreteStates;


import com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.GameContext;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.GameState;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Player;

public class XWonState implements GameState {
    @Override
    public void next(GameContext gamecontext,Player player,boolean hasWon){
        
    }
    @Override
    public boolean isGameOver() {
        // TODO Auto-generated method stub
        return true;
    }
}
