package org.example;

/*
 * Наследник Espresso (Эспрессо).
 * Описание: наследует базовый класс CoffeeDrink, добавляет поле "крепость".
 */
public class Espresso extends CoffeeDrink {

    private int strength; // Крепость (1-10)

    /*
     * Конструктор с параметрами.
     * Принимает: name (название), volume (объем), price (цена), strength (крепость).
     * Возвращает: ничего (создает объект).
     */
    public Espresso(String name, int volume, double price, int strength) {
        super(name, volume, price);
        setStrength(strength); // проверка через сеттер
    }

    /*
     * Геттер для поля strength.
     * Принимает: ничего.
     * Возвращает: число (крепость напитка).
     */
    public int getStrength() {
        return strength;
    }

    /*
     * Сеттер для поля strength.
     * Принимает: значение крепости (int strength)
     * Возвращает: ничего.
     * Бросает исключение IllegalArgumentException, если значение < 1 или > 10.
     */
    public void setStrength(int strength) {
        if (strength < 1 || strength > 10) {
            throw new IllegalArgumentException("Крепость должна быть от 1 до 10");
        }
        this.strength = strength;
    }

    //Реализует абстрактный метод родителя (выводит способ приготовления эспрессо).
    @Override
    public void prepare() {
        System.out.println("\nГотовим эспрессо \"" + name + "\". Крепость: " + strength + "/10.");
    }
}