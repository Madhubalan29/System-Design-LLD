package com.example.lld.LLDQuestionsPractice.TicTacToe;

public class Player {
    Symbol symbol;
    PlayerStrategy strategy;
    public Player(Symbol symbol, PlayerStrategy strategy) {
        this.symbol = symbol;
        this.strategy = strategy;
    }
    public Symbol getSymbol() {
        return symbol;
    }
    public PlayerStrategy getStrategy() {
        return strategy;
    }
    
}
