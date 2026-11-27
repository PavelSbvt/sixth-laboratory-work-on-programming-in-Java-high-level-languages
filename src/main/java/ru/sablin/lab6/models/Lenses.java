package ru.sablin.lab6.models;

import ru.sablin.lab6.utils.Rich;


/**
 * Класс для объективов. наследник абстрактоного класса товар
 */
public class Lenses extends Product{
    /**
     * Модель объектива
     */
    private String model;

    /**
     * Фокусное расстояние
     */
    private String focalLength;

    /**
     * Байонет
     */
    private String bayonet;

    /**
     * Светосила (максимальный размер диафрагмы)
     */
    private String luminosity;

    // Геттеры
    public String getModel(){
        return this.model;
    }
    public String getFocalLength(){
        return this.focalLength;
    }
    public String getBayonet(){
        return this.bayonet;
    }
    public String getLuminosity(){
        return this.luminosity;
    }

    // Сеттеры
    public void setModel(String model){
        this.model = model;
    }
    public void setFocalLength(String focalLength){
        this.focalLength = focalLength;
    }
    public void setBayonet(String bayonet){
        this.bayonet = bayonet;
    }
    public void setLuminosity(String luminosity){
        this.luminosity = luminosity;
    }

    /**
     * Конструктор класса объективов
     * @param model - модель
     * @param article - артикул
     * @param warrantyMonths - месяцев гарантии
     * @param price - ценв
     * @param brand - бренд, производитель
     * @param bayonet - байонет объектива
     * @param focalLength - фокусное расстояние объектива
     * @param luminosity - светосила, максимальный размер диафрагмы
     */
    public Lenses(String model,
                  int article,
                  int warrantyMonths,
                  double price,
                  String brand,
                  String focalLength,
                  String luminosity,
                  String bayonet){
        String category = "Объективы";

        super(article, category, warrantyMonths, price, brand);

        this.luminosity = luminosity;
        this.bayonet = bayonet;
        this.focalLength = focalLength;
        this.model = model;
    }

    /**
     * Метод для вывода информации об оьъективе
     */
    @Override
    public void showInfo(){
        Rich.simpleLog("Краткая сводка о товаре:");
        Rich.debugLog("Категория: " + this.getCategory());
        Rich.debugLog("Артикул: " + this.getArt());
        Rich.debugLog("Бренд: " + this.getBrand());
        Rich.debugLog("Модель: " + this.getModel());
        Rich.debugLog("Фокусное расстояние: " + this.getFocalLength());
        Rich.debugLog("Светосила: " + this.getLuminosity());
        Rich.debugLog("Байонет: " + this.getBayonet());
    }

    /**
     * метод для получения текста с описанием состояний объекта
     */
    @Override
    public String getInfoByString() {
        return "Краткая сводка о товаре: \n" +
                "Категория: " + this.getCategory() + "\n" +
                "Артикул: " + this.getArt() + "\n" +
                "Бренд: " + this.getBrand() + "\n" +
                "Модель: " + this.getModel() + "\n" +
                "Фокусное расстояние: " + this.getFocalLength() + "\n" +
                "Светосила: " + this.getLuminosity() + "\n" +
                "Байонет: " + this.getBayonet();
    }
}
