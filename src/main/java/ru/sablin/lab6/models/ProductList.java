package ru.sablin.lab6.models;

import ru.sablin.lab6.utils.Rich;

import java.util.ArrayList;
import java.util.List;


/**
   Универсальный обобщённый класс для хранения коллекции с продуктами магазина
    для работы с дочерними классами от Product
 */
public class ProductList<T extends Product> {
    /**
     * Хранит список с объектами дочернего класса от продукта
     */
    private final List<T> items = new ArrayList<>();



    /**
     * Метод для добавления элементов в общй список
     */
    public void addItem(T item){
        items.add(item);

        if (item instanceof CamerasNikon){
            Rich.debugLog("Добавлена камера: " + ((CamerasNikon) item).getModel());
        }
//        Rich.debugLog("Добавлен товар: " + );
    }
}
