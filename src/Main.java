import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(1, 2);        // 1 + 2 = 3
        int b = calc.minus.apply(1, 1);       // 1 - 1 = 0

        /*
         * ОШИБКА: На ноль делить нельзя!
         * Причина:
         * Деление на ноль для целочисленных типов (int) недопустимо.
         * В отличие от чисел с плавающей точкой (double), где 1.0 / 0.0 = Infinity,
         * целочисленное деление на 0 вызывает исключение во время выполнения.
         *
         * Решения:
         * 1. Проверять делитель перед операцией с помощью Predicate (isNotZero).
         * 2. Сделать реализацию devide безопасной (возвращает 0 при y=0).
         */


        if (calc.isNotZero.test(b)) {
            int c = calc.devide.apply(a, b);
            calc.println.accept(c);
        } else {
            System.out.println("ОШИБКА: На ноль делить нельзя!");
            calc.println.accept(0);
        }

        int safeResult = calc.devide.apply(a, b);
        System.out.print("Результат деления (безопасный): ");
        calc.println.accept(safeResult);

        // Примеры операций
        System.out.print("4 в квадрате: ");
        calc.println.accept(calc.pow.apply(4)); // 4 * 4 = 16
        System.out.print("Модуль числа -7: ");
        calc.println.accept(calc.abs.apply(-7)); // |-7| = 7
        System.out.print("Число 5 положительное? ");
        calc.println.accept(calc.isPositive.test(5) ? 1 : 0); // true → 1
        System.out.print("Число 3 не равно нулю? ");
        calc.println.accept(calc.isNotZero.test(3) ? 1 : 0); // false → 0
    }
}

class Calculator {

    public static final Supplier<Calculator> instance = Calculator::new;

    public final BinaryOperator<Integer> plus = (x, y) -> x + y;
    public final BinaryOperator<Integer> minus = (x, y) -> x - y;
    public final BinaryOperator<Integer> multiply = (x, y) -> x * y;
    public final BinaryOperator<Integer> devide = (x, y) -> y != 0 ? x / y : 0;
    public final UnaryOperator<Integer> pow = x -> x * x;
    public final UnaryOperator<Integer> abs = x -> x > 0 ? x : -x;
    public final Predicate<Integer> isPositive = x -> x > 0;
    public final Predicate<Integer> isNotZero = x -> x != 0;
    public final Consumer<Integer> println = System.out::println;
}