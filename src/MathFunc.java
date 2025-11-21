package MathCalculable;
public class MathFunc implements MathCalculable {

    @Override
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    @Override
    public double complexModulus(double real, double imaginary) {
        return Math.sqrt(real * real + imaginary * imaginary);
    }

    // Метод для вычисления длины окружности
    public double circleLength(double radius) {
        return 2 * PI * radius;
    }

    // Метод для вычисления площади круга
    public double circleArea(double radius) {
        return PI * power(radius, 2);
    }
}