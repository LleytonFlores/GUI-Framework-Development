package com.gabriel.draw.model;


import com.gabriel.draw.service.RectangleRendererService;
import lombok.Data;
import com.gabriel.drawfx.model.Shape;
import java.awt.*;

@Data
public class Rectangle extends Shape {

    public Rectangle(Point start, Point end, Color color){
        super(start);
        this.setEnd(end);
        this.setRendererService(new RectangleRendererService());
        this.setColor(Color.RED);
    }
}
