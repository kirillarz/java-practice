package org.example;

import java.time.LocalDate;
import java.util.Objects;

public class PresentationDocument extends Document {
    private int slideCount;

    public PresentationDocument (String title, String author, LocalDate modificationDate, int slideCount) {
        super(title, author, modificationDate);
        this.slideCount = slideCount;
    }


    @Override
    public String getDescription () {
        return super.getDescription() + ", кол-во слайдов: " + slideCount;
    }



    @Override
    public int getSize() {
        return slideCount * 1000;
    }


    @Override
    public boolean equals (Object obj) {
        if (super.equals(obj) == false) {return false;}

        PresentationDocument other = (PresentationDocument) obj;

        if (this.slideCount==other.slideCount) {return true;}
        return false;
    }

    @Override
    public int hashCode () {
        return Objects.hash(super.hashCode(), slideCount);
    }
}
