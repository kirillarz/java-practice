package org.example;

import java.time.LocalDate;
import java.util.Objects;

public class TextDocument extends Document {
    private int pageCount;
    private int wordCount;

    public TextDocument (String title, String author, LocalDate modificationDate, int pageCount, int wordCount) {
        super(title, author, modificationDate);
        this.pageCount = pageCount;
        this.wordCount = wordCount;
    }

    @Override
    public String getDescription () {
        return super.getDescription() + ", кол-во страниц: " + pageCount + ", кол-во слов: " + wordCount;
    }

    @Override
    public int getSize() {
        return wordCount * 6;
    }

    @Override
    public boolean equals (Object obj) {
       if (super.equals(obj) == false) {return false;}

        TextDocument other = (TextDocument) obj;

       if (this.pageCount==other.pageCount && this.wordCount == other.wordCount) {return true;}
       return false;
    }

    @Override
    public int hashCode () {
        return Objects.hash(super.hashCode(), pageCount, wordCount);
    }
}
