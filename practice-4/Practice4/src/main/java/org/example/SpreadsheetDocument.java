package org.example;

import java.time.LocalDate;
import java.util.Objects;

public class SpreadsheetDocument extends Document {
    private int sheetCount;
    private int cellCount;

    public SpreadsheetDocument (String title, String author, LocalDate modificationDate, int sheetCount, int cellCount) {
        super(title, author, modificationDate);
        this.sheetCount = sheetCount;
        this.cellCount = cellCount;
    }


    @Override
    public String getDescription () {
        return super.getDescription() + ", кол-во листов: " + sheetCount + ", кол-во ячеек: " + cellCount;
    }



    @Override
    public int getSize() {
        return cellCount * 10;
    }

    @Override
    public boolean equals (Object obj) {
        if (super.equals(obj) == false) {return false;}

        SpreadsheetDocument other = (SpreadsheetDocument) obj;

        if (this.sheetCount==other.sheetCount && this.cellCount == other.cellCount) {return true;}
        return false;
    }

    @Override
    public int hashCode () {
        return Objects.hash(super.hashCode(), sheetCount, cellCount);
    }
}
