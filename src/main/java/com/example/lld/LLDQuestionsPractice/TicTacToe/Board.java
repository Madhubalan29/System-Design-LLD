package com.example.lld.LLDQuestionsPractice.TicTacToe;

public class Board {
    private final int rows;
    private final int cols;
    private Symbol[][] board;
    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        board = new Symbol[rows][cols];
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                board[i][j] = Symbol.EMPTY;
            }
        }
    }
    public boolean isValidMove(Position position) {
        if(position.x < 0 || position.x >= rows || position.y < 0 || position.y >= cols) {
            return false;
        }
        return board[position.x][position.y] == Symbol.EMPTY;
    }
    public void makeMove(Position position, Symbol symbol) {
        if(isValidMove(position)) {
            board[position.x][position.y] = symbol;
        }
    }

    public void checkGameState(GameContext context, Player player) {
        for (int i = 0; i < rows; i++) {
      if (board[i][0] != Symbol.EMPTY && isWinningLine(grid[i])) {
        context.next(currentPlayer, true);
        return;
      }
    }
    for (int i = 0; i < cols; i++) {
      Symbol[] column = new Symbol[rows];
      for (int j = 0; j < rows; j++) {
        column[j] = board[j][i];
      }
      if (column[0] != Symbol.EMPTY && isWinningLine(column)) {
        context.next(currentPlayer, true);
        return;
      }
    }
    Symbol[] diagonal1 = new Symbol[Math.min(rows, cols)];
    Symbol[] diagonal2 = new Symbol[Math.min(rows, cols)];
    for (int i = 0; i < Math.min(rows, cols); i++) {
      diagonal1[i] = board[i][i];
      diagonal2[i] = board[i][cols - 1 - i];
    }
    if (diagonal1[0] != Symbol.EMPTY && isWinningLine(diagonal1)) {
       context.next(currentPlayer, true);
      return;
    }
    if (diagonal2[0] != Symbol.EMPTY && isWinningLine(diagonal2)) {
       context.next(currentPlayer, true);
      return;
    }// Check rows, columns and diagonals for a win or draw
    }
     private boolean isWinningLine(Symbol[] line) {
    Symbol first = line[0];
    for (Symbol s : line) {
      if (s != first) {
        return false;
      }
    }
    return true;
  }
    public void displayBoard() {
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
            if (i < rows - 1) {
                System.out.println("---+---+---");
            }
        }
    }
}
