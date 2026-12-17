package org.example;

/*
 * Наследник Latte (Латте).
 * Описание: наследует CoffeeDrink и реализует интерфейс Sweetable (можно добавить сахар).
 */
public class Latte extends CoffeeDrink implements Sweetable {

    private String milkType; // Тип молока

    /*
     * Конструктор с параметрами.
     * Принимает: name (название), volume (объем), price (цена), milkType (тип молока).
     * Возвращает: ничего (создает объект).
     */
    public Latte(String name, int volume, double price, String milkType) {
        super(name, volume, price);
        this.milkType = milkType;
    }

    /*
     * Переопределённый метод prepare().
     * Принимает: ничего.
     * Возвращает: ничего.
     * Описание: выводит способ приготовления латте (с указанием типа молока).
     */
    @Override
    public void prepare() {
        System.out.println("Готовим латте \"" + name + "\" на " + milkType + " молоке.");
    }

    /*
     * Реализация метода интерфейс addSugar().
     * Принимает: количество ложек сахара (int spoons).
     * Возвращает: ничего.
     * Описание: добавляет сахар в латте.
     */
    @Override
    public void addSugar(int spoons) {
        System.out.println("В латте \"" + name + "\" добавлено " + spoons + " ложек сахара.");
    }
}