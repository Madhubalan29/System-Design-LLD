package com.example.lld.LLDQuestionsPractice.TicTacToe;

import java.util.Scanner;

public class HumanPlayerStrategy implements PlayerStrategy {

    private Scanner scanner;
    private String playerName;

    public HumanPlayerStrategy(String playerName) {
        this.playerName = playerName;
        this.scanner = new Scanner(System.in);
    }
    @Override
    public Position makeMove(Board board) {
        
        while(true){
            System.out.printf("%s, enter your move (row and column): ", playerName);
            try{
                int x = scanner.nextInt();
                int y = scanner.nextInt();
                Position pos = new Position(x, y);
                if(board.isValidMove(pos)) {
                    return pos;
                } else {
                    System.out.println("Invalid move. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter two integers for row and column.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
    }
    
}
