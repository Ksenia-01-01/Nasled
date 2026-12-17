package org.example;

/*
 * Главный класс.
 * Описание: демонстрация работы классов
 * Выполнила: Семёнова Ксения АПК-25
 */
public class Main {

    public static void main(String[] args) {

        // Создаем массив ссылок на базовый класс
        CoffeeDrink[] menu = new CoffeeDrink[3];

        // Заполняем объектами наследников
        menu[0] = new Espresso("Ристретто", 30, 150.0, 9);
        menu[1] = new Latte("Латте на овсяном", 300, 250.0, "овсяном");
        menu[2] = new ColdBrew("Колд брю классик", 400, 300.0, 12);

        // Вызов методов
        for (CoffeeDrink drink : menu) {
            drink.prepare(); // Вызов переопределенного метода
            drink.serve();   // Вызов общего метода
            System.out.println();
        }

        System.out.println("Добавление сахара (Интерфейс)");
        // Проверка, реализует ли объект интерфейс Sweetable
        for (CoffeeDrink drink : menu) {
            if (drink instanceof Sweetable) {
                Sweetable sweetDrink = (Sweetable) drink; // Приведение типа к интерфейсу
                sweetDrink.addSugar(2);
            } else {
                System.out.println("Напиток \"" + drink.name + "\" нельзя подсластить.");
            }
        }
    }
}