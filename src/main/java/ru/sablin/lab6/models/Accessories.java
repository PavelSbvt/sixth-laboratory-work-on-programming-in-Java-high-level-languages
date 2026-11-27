package ru.sablin.lab6.models;


import ru.sablin.lab6.utils.Rich;

/**
 * Класс аксессура для камеры или объектива. дочерний от абстрактного класса продукта
 */
public class Accessories extends Product{
    /**
     * тип аксессуара
     */
    private String type;

    /**
     * свместимость
     */
    private String compatibility;

    /**
     * Материал
     */
    private String material;

    /**
     * Характеристики основные (в виде строки, чтобы упростить)
     */
    private String generalCharacteristics;

    /**
     * Наименоеание аксесуара - типа модель
     */
     private String accessoryName;

    // Геттеры
    public String getType(){
        return this.type;
    }
    public String getCompatibility(){
        return this.compatibility;
    }
    public String getMaterial(){
        return this.material;
    }
    public String getGeneralCharacteristics(){
        return this.generalCharacteristics;
    }

    public String getAccessoryName() {
        return accessoryName;
    }
    // Сеттеры

    public void setAccessoryName(String accessoryName) {
        this.accessoryName = accessoryName;
    }

    public void setCompatibility(String compatibility) {
        this.compatibility = compatibility;
    }

    public void setGeneralCharacteristics(String generalCharacteristics) {
        this.generalCharacteristics = generalCharacteristics;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public void setType(String type) {
        this.type = type;
    }

    /**
     * Конструктор класс аксессуаров
     * @param article - артикул
     * @param warrantyMonths - месяцев гарантии
     * @param price - цена
     * @param brand - производитель
     * @param accessoryName - наименовние аксессуара
     * @param type - тип аксессуара
     * @param material - метириал/ы
     * @param compatibility - совместимость
     * @param generalCharacteristics - основные характеристики
     */
    public Accessories(int article,
                       int warrantyMonths,
                       double price,
                       String brand,
                       String accessoryName,
                       String type,
                       String material,
                       String compatibility,
                       String generalCharacteristics){
        String category = "Аксессуары";

        super(article, category, warrantyMonths, price, brand);

        this.accessoryName = accessoryName;
        this.type = type;
        this.material = material;
        this.compatibility = compatibility;
        this.generalCharacteristics = generalCharacteristics;
    }

    /**
     * Метод для вывода информации об объекте
     */
    @Override
    public void showInfo(){
        Rich.simpleLog("Краткая сводка о товаре:");
        Rich.debugLog("Категория: " + this.getCategory());
        Rich.debugLog("Тип: " + this.getType());
        Rich.debugLog("Артикул: " + this.getArt());
        Rich.debugLog("Бренд: " + this.getBrand());
        Rich.debugLog("Наименование аксессуара: " + this.getAccessoryName());
        Rich.debugLog("Основные характеристики: " + this.getGeneralCharacteristics());
        Rich.debugLog("Материалы: " + this.getMaterial());
        Rich.debugLog("Совместимость: " + this.getCompatibility());
    }

    /**
     * метод для получения текста с описанием состояний объекта
     */
    @Override
    public String getInfoByString(){
        return "Краткая сводка о товаре: \n" +
                "Категория: " + this.getCategory() + "\n" +
                "Тип: " + this.getType() + "\n" +
                "Артикул: " + this.getArt() + "\n" +
                "Наименование аксессуара: " + this.getAccessoryName() + "\n" +
                "Бренд: " + this.getBrand() + "\n" +
                "Основные характеристики: " + this.getGeneralCharacteristics() + "\n"+
                "Материалы: " + this.getMaterial() + "\n" +
                "Совместимость: " + this.getCompatibility();
    }
}
