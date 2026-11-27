package ru.sablin.lab6;

import ru.sablin.lab6.models.Product;
import ru.sablin.lab6.models.ProductList;
import ru.sablin.lab6.models.CamerasNikon;
import ru.sablin.lab6.models.Lenses;
import ru.sablin.lab6.models.Accessories;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class UI {
    private JPanel panel;
    private JLabel marketLabel;
    private JButton buttonPersonalInfo;
    private JButton buttonBuscet;
    private JButton catalogButton;
    private JButton favouritesButton;
    private JButton recommendationsButton;
    private JScrollPane scrollArea;

    // Поля класса UI
    private ProductList<CamerasNikon> cameraList;
    private ProductList<Lenses> lensList;
    private ProductList<Accessories> accessoryList;
    private ProductList<Lenses> favouritesList;
    private ProductList<Accessories> recommendationsList;

    // Конструктор UI
    public UI() {
        initData();
        initUI();
    }

    /**
     * инициализаци ui
     */
    private void initUI() {
        cardsContainer = new JPanel();
        scrollArea.setViewportView(cardsContainer);

        // Привязываем кнопки к показу разных коллекций
        catalogButton.addActionListener(e -> {
            JPopupMenu popupMenu = new JPopupMenu();

            JMenuItem camerasItem = new JMenuItem("Камеры Nikon");
            JMenuItem lensesItem = new JMenuItem("Объективы");
            JMenuItem accessoriesItem = new JMenuItem("Аксессуары");

            // Привязываем действия к пунктам
            camerasItem.addActionListener(ev -> displayCollectionInUI(cameraList));
            lensesItem.addActionListener(ev -> displayCollectionInUI(lensList));
            accessoriesItem.addActionListener(ev -> displayCollectionInUI(accessoryList));

            popupMenu.add(camerasItem);
            popupMenu.add(lensesItem);
            popupMenu.add(accessoriesItem);

            popupMenu.show(catalogButton, 0, catalogButton.getHeight() - 100);
        });
        favouritesButton.addActionListener(e -> SwingUtilities.invokeLater(() -> displayCollectionInUI(favouritesList)));
        recommendationsButton.addActionListener(e -> SwingUtilities.invokeLater(() -> displayCollectionInUI(recommendationsList)));

        // Кнопка корзины (пока просто выводит заглушку)
        buttonBuscet.addActionListener(e -> {
            JOptionPane.showMessageDialog(panel, "Корзина пока пуста!");
        });

        displayCollectionInUI(cameraList);
    }

    /**
     * Метод для инициализации данных и заколнения коллекций
     */
    private void initData() {
        cameraList = new ProductList<>();
        lensList = new ProductList<>();
        accessoryList = new ProductList<>();
        favouritesList = new ProductList<>();
        recommendationsList = new ProductList<>();

        // камеры
        cameraList.addItem(new CamerasNikon(1, 12, "D600", 24.3, 45000.0, 2012, "body", "None", 123456, 85000));
        cameraList.addItem(new CamerasNikon(2, 12, "D750", 24.3, 75000.0, 2014, "kit", "24-120mm", 654321, 45000));
        cameraList.addItem(new CamerasNikon(3, 6, "D850", 45.7, 180000.0, 2017, "body", "None", 112233, 12000));
        cameraList.addItem(new CamerasNikon(4, 12, "D800", 24.5, 100000.0, 2020, "kit", "24-70mm", 998877, 5000));

        // объективы
        lensList.addItem(new Lenses("50mm f/1.8G", 11, 12, 15000.0, "Nikon", "50mm", "f/1.8", "Nikon F"));
        lensList.addItem(new Lenses("24-70mm f/2.8E VR", 12, 24, 120000.0, "Nikon", "24-70mm", "f/2.8", "Nikon F"));
        lensList.addItem(new Lenses("70-200mm f/2.8 FL", 13, 24, 160000.0, "Nikon", "70-200mm", "f/2.8", "Nikon F"));
        lensList.addItem(new Lenses("Z 35mm f/1.8 S", 14, 12, 45000.0, "Nikon", "35mm", "f/1.8", "Nikon Z"));

        // аксессуары
        accessoryList.addItem(new Accessories(21, 6, 3500.0, "Nikon", "Сумка Nikon", "Сумка", "Нейлон", "Все камеры", "Водозащитная"));
        accessoryList.addItem(new Accessories(22, 3, 1200.0, "Nikon", "Карта памяти 64GB", "Карта памяти", "Пластик/Чип", "Z6 II, D850", "SDXC, UHS-II"));
        accessoryList.addItem(new Accessories(23, 12, 8000.0, "Nikon", "Штатив Manfrotto", "Штатив", "Карбон", "Универсальный", "Макс. высота 160см"));
        accessoryList.addItem(new Accessories(24, 1, 500.0, "Nikon", "Крышка объектива", "Аксессуар", "Пластик", "Диаметр 77мм", "Оригинальная"));

        // Избранное
        favouritesList.addItem(new Lenses("50mm f/1.8G", 11, 12, 15000.0, "Nikon", "50mm", "f/1.8", "Nikon F"));
        favouritesList.addItem(new Lenses("35mm f/1.8 G", 14, 12, 45000.0, "Nikon", "35mm", "f/1.8", "Nikon Z"));

        // Нрекоммендации
        recommendationsList.addItem(new Accessories(23, 12, 8000.0, "Manfrotto", "Штатив Manfrotto", "Штатив", "Карбон", "Универсальный", "Макс. высота 160см"));
        recommendationsList.addItem(new Accessories(24, 1, 500.0, "Nikon", "Крышка объектива", "Аксессуар", "Пластик", "Диаметр 77мм", "Оригинальная"));
    }

    // Для карточек
    private JPanel cardsContainer;

    /**
     * Функция для генерации карточек товаров по каждому элементу коллекцции
     *
     * @param collection - массив с элементами дочерних для продукта классов
     */
    public void displayCollectionInUI(ProductList<? extends Product> collection) {
        cardsContainer.removeAll();
        cardsContainer.setLayout(new BoxLayout(cardsContainer, BoxLayout.Y_AXIS));

        // Чтобы карточки не прилипали к краям, добавим отступы самой панели
        cardsContainer.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        cardsContainer.setBackground(new Color(0xF2F7F5)); // Светло-зеленый фон контейнера

        for (int i = 0; i < collection.size(); i++) {
            Product product = collection.get(i);

            // стилизация карточки
            JPanel card = new JPanel();
            card.setLayout(new BorderLayout());
            card.setBackground(Color.WHITE); // Белая карточка
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(0x7BC4A4), 1, true),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
            ));

            // картинка
            JLabel imageLabel = new JLabel();
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
            String imagePath = "/images/default.png";

            if (product instanceof CamerasNikon) imagePath = "/images/camera-nikon.jpg";
            else if (product instanceof Lenses) imagePath = "/images/tamron.jpg";
            else if (product instanceof Accessories) imagePath = "/images/accessory.jpg";

            try {
                java.net.URL imgURL = getClass().getResource(imagePath);
                if (imgURL != null) {
                    ImageIcon originalIcon = new ImageIcon(imgURL);
                    Image scaledImage = originalIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                    imageLabel.setIcon(new ImageIcon(scaledImage));
                } else {
                    imageLabel.setText("Нет фото");
                }
            } catch (Exception ex) {
                imageLabel.setText("Ошибка");
            }
            imageLabel.setPreferredSize(new Dimension(110, 110));

            // заголовок и цена
            String title = "";
            if (product instanceof CamerasNikon) title = ((CamerasNikon) product).getModel();
            else if (product instanceof Lenses) title = ((Lenses) product).getModel();
            else if (product instanceof Accessories) title = ((Accessories) product).getAccessoryName();

            JLabel titleLabel = new JLabel(title);
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
            titleLabel.setForeground(new Color(0x2C3E35));

            // цена
            JLabel priceLabel = new JLabel(product.getPrice() + " ₽");
            priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
            priceLabel.setForeground(new Color(0x27AE60));

            // Панель для заголовка и цены
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBackground(Color.WHITE);
            headerPanel.add(titleLabel, BorderLayout.WEST);
            headerPanel.add(priceLabel, BorderLayout.EAST);

            // информация
            JTextArea infoArea = new JTextArea();
            infoArea.setEditable(false);
            infoArea.setLineWrap(true);
            infoArea.setWrapStyleWord(true);
            infoArea.setOpaque(false);
            infoArea.setForeground(new Color(0x555555));
            infoArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            infoArea.setVisible(false);

            // --- КНОПКА ---
            JButton infoButton = new JButton("Подробнее");
            infoButton.setBackground(new Color(0x7BC4A4));
            infoButton.setForeground(Color.WHITE);
            infoButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
            infoButton.setFocusPainted(false);
            infoButton.setOpaque(true);
            infoButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
            infoButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Логика кнопки (показать/скрыть)
            infoButton.addActionListener(e -> {
                if (infoArea.isVisible()) {
                    infoArea.setVisible(false);
                    infoButton.setText("Подробнее");
                } else {
                    infoArea.setText(product.getInfoByString());
                    infoArea.setVisible(true);
                    infoButton.setText("Скрыть");
                }
                // Перерисовываем, чтобы карточка изменила размер
                card.revalidate();
                card.repaint();
                cardsContainer.revalidate();
                cardsContainer.repaint();
            });

            // Карточка
            // Левая часть: Картинка
            JPanel leftPanel = new JPanel(new BorderLayout());
            leftPanel.setBackground(Color.WHITE);
            leftPanel.add(imageLabel, BorderLayout.NORTH);

            // Заголовок, Цена, Кнопка, Информация
            JPanel rightPanel = new JPanel(new BorderLayout(0, 10));
            rightPanel.setBackground(Color.WHITE);

            JPanel topTextPanel = new JPanel(new BorderLayout());
            topTextPanel.setBackground(Color.WHITE);
            topTextPanel.add(headerPanel, BorderLayout.NORTH);

            // Панель для кнопки
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
            buttonPanel.setBackground(Color.WHITE);
            buttonPanel.add(infoButton);
            topTextPanel.add(buttonPanel, BorderLayout.SOUTH);

            rightPanel.add(topTextPanel, BorderLayout.NORTH);
            rightPanel.add(infoArea, BorderLayout.CENTER); // Сюда будет выводиться текст

            // Главная сборка
            card.add(leftPanel, BorderLayout.WEST);
            card.add(rightPanel, BorderLayout.CENTER);

            // Добавление в контейнер
            cardsContainer.add(card);
            cardsContainer.add(Box.createRigidArea(new Dimension(0, 15))); // Отступ между карточками
        }

        // обновление интерфейса
        cardsContainer.revalidate();
        cardsContainer.repaint();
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