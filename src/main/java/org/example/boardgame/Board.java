package org.example.boardgame;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Board {

    private int rows;
    private int columns;
    private Piece[][] piece;

    public Board(int rows, int columns){
        if(rows < 1 || columns < 1)throw new BoardException("Error creating board: there must be at least 1 row and 1 column");

        this.rows = rows;
        this.columns = columns;
        this.piece = new Piece [rows][columns];
    }

    public Piece piece(int row, int column){
        if(!positionExists(row, column))throw new BoardException("Position not on the board");

        return this.piece[row][column];
    }

    public Piece piece(Position position){
        if(!positionExists(position))throw new BoardException("Position not on the board");

        return this.piece[position.getRow()][position.getColumn()];
    }

    public void placePiece( Piece piece, Position position){
        if(thereIsAPiece(position))throw new BoardException("there is already a piece on position"
                + position);

        this.piece[position.getRow()][position.getColumn()] = piece;
        piece.position = position;
    }

    public Piece removePiece(Position position){
        if(!positionExists(position))throw new BoardException("Position not on the board");

        if(piece(position) == null)return null;

        Piece aux = piece(position);
        aux.position = null;
        this.piece[position.getRow()][position.getColumn()] = null;
        return aux;
    }

    private Boolean positionExists(int row, int column){
        return row >= 0 && row < this.rows
                && column >= 0 && column < this.columns;
    }

    private Boolean positionExists(Position position){
        return positionExists(position.getRow(), position.getColumn());
    }

    private Boolean thereIsAPiece(Position position){
        if(!positionExists(position))throw new BoardException("Position not on the board");

        return piece(position) != null;
    }
}
