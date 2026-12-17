package org.example;

/*
 * Наследник ColdBrew (Колд брю).
 * Описание: наследует CoffeeDrink и реализует интерфейс Sweetable.
 */
public class ColdBrew extends CoffeeDrink implements Sweetable {

    private int hoursSteeped; // Часы настаивания

    /*
     * Конструктор с параметрами.
     * Принимает: name (название), volume (объем), price (цена), hoursSteeped (часы настаивания).
     * Возвращает: ничего (создает объект).
     */
    public ColdBrew(String name, int volume, double price, int hoursSteeped) {
        super(name, volume, price);
        setHoursSteeped(hoursSteeped);
    }

    /*
     * Геттер для часов настаивания.
     * Принимает: ничего.
     * Возвращает: часы настаивания (int).
     */
    public int getHoursSteeped() {
        return hoursSteeped;
    }

    /*
     * Сеттер для часов настаивания.
     * Принимает: новое значение часов (int hoursSteeped).
     * Возвращает: ничего.
     * Бросает исключение IllegalArgumentException если значение <= 0.
     */
    public void setHoursSteeped(int hoursSteeped) {
        if (hoursSteeped <= 0) {
            throw new IllegalArgumentException("Часы настаивания должны быть > 0");
        }
        this.hoursSteeped = hoursSteeped;
    }

    //Выводит способ приготовления колд брю
    @Override
    public void prepare() {
        System.out.println("Настаиваем колд брю \"" + name + "\" " + hoursSteeped + " часов.");
    }

    /*
     * Реализация метода интерфейса addSugar().
     * Принимает: количество ложек сахара (int spoons).
     * Возвращает: ничего.
     * Описание: добавляет сахар в колд брю.
     */
    @Override
    public void addSugar(int spoons) {
        System.out.println("В колд брю \"" + name + "\" добавлено " + spoons + " ложек сахара.");
    }
}