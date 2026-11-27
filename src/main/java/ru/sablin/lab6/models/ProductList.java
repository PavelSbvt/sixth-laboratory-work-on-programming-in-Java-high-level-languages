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
     * Метод для добавления элементов в общий список
     * @param item - объект классов наследников
     */
    public void addItem(T item){
        items.add(item);

        if (item instanceof CamerasNikon){
            Rich.debugLog("Добавлена камера: " + ((CamerasNikon) item).getModel());
        }
//        Rich.debugLog("Добавлен товар: " + );
        if (item instanceof Lenses){
            Rich.debugLog("Добавлен объектив: " + ((Lenses) item).getModel());
        }
        if (item instanceof Accessories){
            Rich.debugLog("Добавлен аксессуар: " + ((Accessories) item).getAccessoryName());
        }
        Rich.debugLog("Размер коллекции: " + items.size());
    }

    /**
     * Метод для удаления
     * @param item объект классов наслдников
     * @return булево - был ли товар удалён или нет.
     */
    public boolean removeItem(T item){
        boolean removed = items.remove(item);
        if (removed) {
            Rich.simpleLog("Товар удален. Текущий размер коллекции: " + items.size());
        } else {
            Rich.warningLog("Товар не найден в коллекции!");
        }
        return removed;
    }

    /**
     * Удаление по индексу
     */
    public T remove(int index) {
        return items.remove(index);
    }

    /**
     * Отображение всей информации о коллекции
     */
    public void showAll() {
        if (items.isEmpty()) {
            Rich.warningLog("Коллекция пуста!");
            return;
        }

        Rich.simpleLog(" Вывод содержимого коллекции (" + items.size() + " шт.)");
        Rich.spacerPoints();
        for (int i = 0; i < items.size(); i++) {
            Rich.debugLog("     Элемент №" + (i + 1));
            items.get(i).showInfo();
        }
        Rich.simpleLog("Конец коллекции");
    }

    /**
     * Получить элемент по индексу
     */
    public T get(int index) {
        return items.get(index);
    }

    /**
     * Узнать текущий размер коллекции
     */
    public int size() {
        return items.size();
    }
}
