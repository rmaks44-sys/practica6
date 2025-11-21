package MathCalculable;

public class Main {
    public static void main(String[] args) {
        // Правильное создание объекта (как в задании)
        MathCalculable mc1 = new MathFunc();

        // Ошибка - закомментировано, так как нельзя создавать экземпляр интерфейса
        // MathCalculable mc2 = new MathCalculable();
        // Тестирование методов
        MathFunc mathFunc = new MathFunc();

        // Тестирование возведения в степень
        System.out.println("2^3 = " + mathFunc.power(2, 3));
        System.out.println("5^2 = " + mathFunc.power(5, 2));

        // Тестирование модуля комплексного числа
        System.out.println("Модуль комплексного числа 3 + 4i = " +
                mathFunc.complexModulus(3, 4));
        System.out.println("Модуль комплексного числа 1 + 1i = " +
                mathFunc.complexModulus(1, 1));

        // Тестирование вычисления длины окружности
        double radius = 5.0;
        System.out.println("Длина окружности с радиусом " + radius + " = " +
                mathFunc.circleLength(radius));

        // Тестирование вычисления площади круга
        System.out.println("Площадь круга с радиусом " + radius + " = " +
                mathFunc.circleArea(radius));

        // Демонстрация работы через интерфейс
        System.out.println("\nЧерез интерфейс:");
        System.out.println("PI = " + MathCalculable.PI);
        System.out.println("2^4 = " + mc1.power(2, 4));
        System.out.println("Модуль 6 + 8i = " + mc1.complexModulus(6, 8));
    }
}