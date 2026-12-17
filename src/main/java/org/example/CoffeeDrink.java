package org.example;

/*
 * Базовый абстрактный класс CoffeeDrink.
 * Описание: содержит общие поля (название, объем, цена) для всех кофейных напитков.
 */
public abstract class CoffeeDrink {

    protected String name;   // Название напитка
    protected int volume;    // Объем в мл
    protected double price;  // Цена

    /*
     * Конструктор с параметрами.
     * Принимает: name (название), volume (объем), price (цена).
     * Возвращает: ничего (создает объект).
     */
    public CoffeeDrink(String name, int volume, double price) {
        this.name = name;
        this.volume = volume;
        this.price = price;
    }

    /*
     * Абстрактный метод prepare().
     * Принимает: ничего.
     * Возвращает: ничего.
     * Описание: каждый наследник обязан сам реализовать, как готовится его напиток.
     */
    public abstract void prepare();

    /*
     * Обычный метод serve() (вывод информации).
     * Принимает: ничего.
     * Возвращает: ничего.
     * Описание: выводит на экран название, объем и цену напитка.
     */
    public void serve() {
        System.out.println("Напиток \"" + name + "\" (" + volume + " мл). Цена: " + price + " руб.");
    }
}