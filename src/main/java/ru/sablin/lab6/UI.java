package ru.sablin.lab6;

import javax.swing.*;

public class UI {
    private JPanel panel;
    private JLabel marketLabel;
    private JButton buttonPersonalInfo;
    private JScrollBar scrollBar1;
    private JButton buttonBuscet;
    private JButton catalogButton;
    private JButton favouritesButton;
    private JButton recommendationsButton;
    private JScrollPane scrollArea;

    /**
     * Функция для создания карточек товаров с камерами для их вывода в UI онлайн магазин
     * @param camerasCount - сколько карточек нужно создать
     */
    public void createCamerasCards(int camerasCount){

    }

    /**
     * Функция для получения панели с Gui-элементами
     *
     * @return возвражает объект JPanel, который содержит все виджеты окна,
     * созданные в Swing Designer
     */
    public JPanel getContentPane() {
        return panel;
    }
}
