package ru.urfu.kirillarz.geometry.storage;

import ru.urfu.kirillarz.geometry.model.ShapeType;

public record ShapeData(
        ShapeType type,
        String name,
        double[] params
) {}