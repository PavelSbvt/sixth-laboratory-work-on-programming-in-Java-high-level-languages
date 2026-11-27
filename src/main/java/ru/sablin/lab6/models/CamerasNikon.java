package ru.sablin.lab6.models;


import ru.sablin.lab6.utils.Rich;

/**
 * класс для камер фирмы Никон, дочерний от класса товара
 */
public class CamerasNikon extends Product{
    /**Имя модели камеры*/
    private String model;
    // количество мегапикселей матрицы
    private double megapixels;
    // год производства
    private int year;
    // комплектация (например, kit или body)
    private String equipment;
    // Комплектный детектив (если комлект без объектива, "нет")
    private String completeLens;
    // Серийный номер
    private int serialNumber;
    // Пробег
    private int mileageOfCamera;

    /**
     * Конструктор абстрактного класса
     * @param article - артикул товара
     * @param warrantyMonths - месяцев гарантии на товар
     * @param model - модель
     * @param megapixels - количество мегапикселей матрицы
     * @param price - цена
     * @param year = год выпуска
     * @param equipment - комплектация
     * @param completeLens - комплектный объектив
     * @param serialNumber - серийный номер
     * @param mileageOfCamera - пробег камеры
     */
    public CamerasNikon(int article,
                        int warrantyMonths,
                        String model,
                        double megapixels,
                        double price,
                        int year,
                        String equipment,
                        String completeLens,
                        int serialNumber,
                        int mileageOfCamera) {
        String category = "Зеркальные камеры";
        String brand = "Nikon";

        super(article, category, warrantyMonths, price, brand);
        this.model = model;
        this.megapixels = megapixels;
        this.year = year;
        this.equipment = equipment;
        this.completeLens = completeLens;
        this.serialNumber = serialNumber;
        this.mileageOfCamera = mileageOfCamera;
    }

    // Геттеры
    public String getModel() {
        return model;
    }
    public double getMegapixels() {
        return megapixels;
    }
    public int getYear() {
        return year;
    }
    public String getEquipment() {
        return equipment;
    }
    public String getCompleteLens() {
        return completeLens;
    }
    public int getSerialNumber() {
        return serialNumber;
    }
    public int getMileageOfCamera() {
        return mileageOfCamera;
    }


    // Сеттеры
    public void setModel(String model) {
        this.model = model;
    }
    public void setMegapixels(double megapixels) {
        this.megapixels = megapixels;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public void setEquipment(String equipment){
        this.equipment = equipment;
    }
    public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
    }
    public void setCompleteLens(String completeLens) {
        this.completeLens = completeLens;
    }
    public void setMileageOfCamera(int mileageOfCamera){
        this.mileageOfCamera = mileageOfCamera;
    }

    /**
     * Функция для вывода краткой сводки по товару
     */
    @Override
    public void showInfo(){
        Rich.simpleLog("Краткая сводка о товаре:");
        Rich.debugLog("Категория: " + this.getCategory());
        Rich.debugLog("Артикул: " + this.getArt());
        Rich.debugLog("Наименование модели камеры: " + this.getModel());
        Rich.debugLog("Бренд: " + this.getBrand());
        Rich.debugLog("Серийный номер камеры: " + this.getSerialNumber());
    }

    /**
     * метод для получения текста с описанием состояний объекта
     */
    @Override
    public String getInfoByString(){
        return "Краткая сводка о товаре: \n" +
                "Категория: " + this.getCategory() + "\n" +
                "Артикул: " + this.getArt() + "\n" +
                "Наименование модели камеры: " + this.getModel() + "\n" +
                "Бренд: " + this.getBrand() + "\n" +
                "Серийный номер камеры: " + this.getSerialNumber();
    }
}
