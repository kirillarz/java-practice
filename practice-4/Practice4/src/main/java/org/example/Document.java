package org.example;

import java.time.LocalDate;
import java.util.Objects;

public class Document {
    private String title;
    private String author;
    private LocalDate modificationDate;

    public Document (String title, String author, LocalDate modificationDate) {
        this.title = title;
        this.author = author;
        this.modificationDate = modificationDate;
    }

    public String getDescription () {
        return "Название: " + title + ", Автор: " + author + ", Дата изменения: " + modificationDate;
    }

    public int getSize() {
        return 0;
    }

    public String getSizeDescription () {
        return "Размер документа: " + getSize();
    }

    @Override
    public String toString () {
        return "Инфо о файле: \n" + this.getDescription() + "\n" + this.getSizeDescription();
    }

    @Override
    public boolean equals (Object obj) {
        if (this == obj) {return true;}

        if (obj == null) {return false;}

        if (this.getClass() != obj.getClass()) {return false;}

        Document other = (Document) obj;

        if (Objects.equals(this.title, other.title) &&
                Objects.equals(this.author, other.author) &&
                Objects.equals(this.modificationDate, other.modificationDate)) {
            return true;
        }

        return false;
    }

    @Override
    public int hashCode () {
        return Objects.hash(title, author, modificationDate);
    }


}
