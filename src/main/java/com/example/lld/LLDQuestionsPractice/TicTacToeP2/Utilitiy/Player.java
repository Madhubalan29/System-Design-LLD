package com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy;

import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Enums.Symbol;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.PlayerStrategy.PlayerStrategy;

public class Player {
    public Symbol symbol;
    public PlayerStrategy playerStrategy;

    public Player(Symbol symbol,PlayerStrategy playerStrategy) {
        this.symbol=symbol;
        this.playerStrategy=playerStrategy;
    }


    
}
