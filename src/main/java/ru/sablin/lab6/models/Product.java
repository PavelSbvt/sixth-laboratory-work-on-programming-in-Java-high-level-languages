package ru.sablin.lab6.models;


/**
 * Абстрактный класс товаров
 */
public abstract class Product {
    /**
     * Артикул товара
     */
    private int article;

    /**
     * Категория товара
     */
    private String category;

    /**
     * Гарантия на товар
     */
    private int warrantyMonths;

    /**
     * Марка, бренд, производитлеь
    */
    private String brand;

    /**
     * Цена
     */
    private double price;

    // Геттеры

    public int getArt(){
        return this.article;
    }

    public String getCategory(){
        return this.category;
    }

    public double getPrice() {
        return price;
    }

    public int getWarrantyMonths(){
        return this.warrantyMonths;
    }

    public String getBrand() {
        return brand;
    }

    // Сеттеры

    public void setArticle(int article){
        this.article = article;
    }

    public void setCategory(String category){
        this.category = category;
    }

    public void setWarrantyMonths(int warrantyMonths){
        this.warrantyMonths = warrantyMonths;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    /**
     * Конструктор абстрактного класса
     * @param article - артикул товара
     * @param category - категория товара
     * @param warrantyMonths - месяцев гарантии
     * @param price - цена товара
     * @param brand - производитель, бренд
     */
    public Product(int article,
                   String category,
                   int warrantyMonths,
                   double price,
                   String brand) {
        this.article = article;
        this.category = category;
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
        this.price = price;
    }

    /**
     * Абстрактный метод для вывода информации о объекте дочернего класс
     */
    public abstract void showInfo();

    /**
     * Абстрактный метод для получения текста с описанием состояний объекта
     */
    public abstract String getInfoByString();
}
