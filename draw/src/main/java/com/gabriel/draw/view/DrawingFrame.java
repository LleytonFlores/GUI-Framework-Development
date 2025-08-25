package com.gabriel.draw.view;

import com.gabriel.draw.controller.DrawingWindowController;
import com.gabriel.drawfx.model.Drawing;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.drawfx.ShapeMode;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;

public class DrawingFrame extends JFrame {


    public DrawingFrame(AppService appService){
        DrawingWindowController drawingWindowController = new DrawingWindowController(appService);
        this.addWindowListener(drawingWindowController);
        this.addWindowFocusListener(drawingWindowController);
        this.addWindowStateListener(drawingWindowController);

        DrawingView drawingView = new DrawingView(appService);
        this.getContentPane().add(drawingView);

        //container with buttons
        JPanel buttonPanel = new JPanel();
        JButton lineButton = new JButton("Line");
        JButton rectangleButton = new JButton("Rectangle");
        JButton ellipseButton = new JButton("Ellipse");

        //listen and change button
        lineButton.addActionListener(e -> appService.setShapeMode(ShapeMode.Line));
        rectangleButton.addActionListener(e -> appService.setShapeMode(ShapeMode.Rectangle));
        ellipseButton.addActionListener(e -> appService.setShapeMode(ShapeMode.Ellipse));

        //add buttons to container
        buttonPanel.add(lineButton);
        buttonPanel.add(rectangleButton);
        buttonPanel.add(ellipseButton);

        //button panel on top
        this.getContentPane().add(buttonPanel, BorderLayout.NORTH);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 500);
        this.setVisible(true);
    }
}