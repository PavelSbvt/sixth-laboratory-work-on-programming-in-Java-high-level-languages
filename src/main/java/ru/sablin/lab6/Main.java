package ru.sablin.lab6;
import ru.sablin.lab6.utils.Rich;

import ru.sablin.lab6.models.CamerasNikon;
import ru.sablin.lab6.models.Accessories;
import ru.sablin.lab6.models.ProductList;
import ru.sablin.lab6.models.Lenses;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Фотомагазин");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        UI ui = new UI();
        frame.setContentPane(ui.getContentPane());
        frame.setSize(900, 700);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    }

