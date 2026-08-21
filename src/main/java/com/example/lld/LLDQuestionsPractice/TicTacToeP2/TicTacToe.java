package com.example.lld.LLDQuestionsPractice.TicTacToeP2;

import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Enums.Symbol;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.GameStateHandler.GameContext;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.PlayerStrategy.PlayerStrategy;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.PlayerStrategy.ConcreteStrategies.HumanPlayerStrategy;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Board;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Player;
import com.example.lld.LLDQuestionsPractice.TicTacToeP2.Utilitiy.Position;

public class TicTacToe {
    private Board board;
    private Player playerX;
    private Player playerO;
    private Player currentPlayer;
    private GameContext gameContext;

    public TicTacToe(int rows, int cols, PlayerStrategy playerX, PlayerStrategy playerO) {
        this.board = new Board(rows, cols);
        this.playerX = new Player(Symbol.X, playerX);
        this.playerO = new Player(Symbol.O, playerO);
        this.currentPlayer = this.playerX;
        this.gameContext = new GameContext();
    }

    public void play() {
        while (!gameContext.isGameOver()) {
            System.out.println("Current Player: " + currentPlayer.symbol);
            Position move = currentPlayer.playerStrategy.makeMove(board);
            if (board.isValidMove(move)) {
                board.placeSymbol(move, currentPlayer.symbol);
                boolean hasWon = board.checkWin(currentPlayer.symbol);
                gameContext.next(currentPlayer, hasWon);
                if (!hasWon) {
                    switchPlayer();
                }
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
        System.out.println("Game Over!");
    }
}
