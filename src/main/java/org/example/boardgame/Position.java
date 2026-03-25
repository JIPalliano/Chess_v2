package org.example.boardgame;

import lombok.Data;

@Data
public class Position {

    private int row;
    private int column;

    public void setValues(int row, int column){
        this.row = row;
        this.column = column;
    }

    @Override
    public String toString(){
        return this.row + "," + this.column;
    }
}
