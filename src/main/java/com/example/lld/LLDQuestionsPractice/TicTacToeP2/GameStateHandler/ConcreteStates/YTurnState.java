package com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.ConcreteStates;

import com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.GameContext;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.GameState;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Player;

public class YTurnState implements GameState{
    @Override
    public void next(GameContext gamecontext, Player player,boolean hasWon){
        if(hasWon){
            gamecontext.setState(new YWonState());
        }
        else{
            gamecontext.setState(new XTurnState());
        }
        
    }
    @Override
    public boolean isGameOver() {
        // TODO Auto-generated method stub
        return false;
    }
}
