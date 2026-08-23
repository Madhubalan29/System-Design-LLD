package com.example.lld.LLDQuestionsPractice.chess.PieceFactory;

public abstract class Piece {
    private boolean isKilled;
    private boolean isWhitePiece;

    public Piece(boolean isWhitePiece) {
        this.isWhitePiece = isWhitePiece;
    }

    public boolean isKilled() {
        return isKilled;
    }

    public void setKilled(boolean isKilled) {
        this.isKilled = isKilled;
    }

    public boolean isWhitePiece() {
        return isWhitePiece;
    }

    public void setWhitePiece(boolean isWhitePiece) {
        this.isWhitePiece = isWhitePiece;
    }

    public abstract boolean canMove();
}
