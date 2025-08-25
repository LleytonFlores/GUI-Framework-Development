package com.gabriel.draw.controller;

import com.gabriel.draw.model.Line;
import com.gabriel.drawfx.DrawMode;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.draw.view.DrawingView;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.drawfx.model.Shape;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class DrawingController  implements MouseListener, MouseMotionListener {
    private Point end;
    final private DrawingView drawingView;

    Shape currentShape;
    AppService appService;
     public DrawingController(AppService appService, DrawingView drawingView){
       this.appService = appService;
         this.drawingView = drawingView;
         drawingView.addMouseListener(this);
         drawingView.addMouseMotionListener(this);
         appService.setDrawMode(DrawMode.Idle);
         //default shape is line
         appService.setShapeMode(ShapeMode.Line);
     }
    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

        if (appService.getDrawMode() == DrawMode.Idle) {
            Point start = e.getPoint();
            Color currentColor = appService.getColor();
            switch (appService.getShapeMode()) {
                case Line ->        currentShape = new com.gabriel.draw.model.Line(start, start, currentColor);
                case Rectangle ->   currentShape = new com.gabriel.draw.model.Rectangle(start, start, currentColor);
                case Ellipse ->     currentShape = new com.gabriel.draw.model.Ellipse(start, start, currentColor);
            }

            if (currentShape != null) {
                appService.setDrawMode(DrawMode.MousePressed);
            }

        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (appService.getDrawMode() == DrawMode.MousePressed && currentShape != null) {
            appService.scale(currentShape, e.getPoint());
            appService.create(currentShape);
            appService.setDrawMode(DrawMode.Idle);
            drawingView.repaint();
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (appService.getDrawMode() == DrawMode.MousePressed && currentShape != null) {
            Point end = e.getPoint();
            //erase previous temp shape
            currentShape.getRendererService().render(drawingView.getGraphics(), currentShape, true);
            //update shape size
            appService.scale(currentShape, end);
            //temp shape
            currentShape.getRendererService().render(drawingView.getGraphics(), currentShape, true);
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {

    }
}
