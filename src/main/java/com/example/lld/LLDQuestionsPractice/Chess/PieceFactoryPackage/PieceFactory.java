package com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage;

import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces.Bishop;
import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces.King;
import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces.Knight;
import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces.Pawn;
import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces.Queen;
import com.example.lld.LLDQuestionsPractice.Chess.PieceFactoryPackage.ConcretePieces.Rook;

public class PieceFactory {
    public static Piece createPiece(String pieceType, boolean isWhitePiece) {
        switch (pieceType.toLowerCase()) {
            case "king":
                return new King(isWhitePiece);
            case "queen":
                return new Queen(isWhitePiece);
            case "rook":
                return new Rook(isWhitePiece);
            case "bishop":
                return new Bishop(isWhitePiece);
            case "knight":
                return new Knight(isWhitePiece);
            case "pawn":
                return new Pawn(isWhitePiece);
            default:
                throw new IllegalArgumentException("Invalid piece type: " + pieceType);
        }
    }
}
