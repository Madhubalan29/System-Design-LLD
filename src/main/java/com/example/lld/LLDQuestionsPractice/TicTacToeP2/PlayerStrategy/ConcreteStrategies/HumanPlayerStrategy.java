package com.example.lld.LLDQuestionsPractice.TicTacToeP2.PlayerStrategy.ConcreteStrategies;

import java.util.Scanner;

import com.example.lld.LLDQuestionsPractice.TicTacToeP2.PlayerStrategy.PlayerStrategy;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Board;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Position;

public class HumanPlayerStrategy implements PlayerStrategy {
    String playerName ;
    Scanner scanner; 
    public HumanPlayerStrategy(String playerName) {
        this.playerName = playerName;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public Position makeMove(Board board) {
        // Implementation for human player move
        System.out.println(playerName + ", enter your move (row and column):");
        int row = scanner.nextInt();
        int col = scanner.nextInt();
        Position pos = new Position(row, col);
        if(board.isValidMove(pos)) {
            return pos;
        } else {
            System.out.println("Invalid move. Try again.");
        }
        return new Position(row, col); // Placeholder return statement
    }
    
}
